package com.scaler.LLD.Module_3.Class_7.homework.concurrency;

import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The same "find a free spot, then occupy it" step, guarded five different ways. Each one pauses for a
 * moment between finding and occupying -- real code does work there (a database round trip) -- which
 * makes the race easy to see.
 */
public final class SpotAllocators {

    private SpotAllocators() {
    }

    public abstract static class SpotAllocator {
        protected final List<ParkingSpot> spots;
        protected final FitRule fitRule;
        private final long pauseMillis;

        protected SpotAllocator(List<ParkingSpot> spots, FitRule fitRule, long pauseMillis) {
            this.spots = spots;
            this.fitRule = fitRule;
            this.pauseMillis = pauseMillis;
        }

        public abstract String name();

        public abstract Optional<ParkingSpot> allocate(VehicleType type) throws InterruptedException;

        protected Optional<ParkingSpot> findAndOccupy(VehicleType type) throws InterruptedException {
            for (ParkingSpot spot : spots) {
                if (fitRule.fits(type, spot.getVehicleType()) && spot.getParkingSpotStatus() == ParkingSpotStatus.EMPTY) {
                    occupy(spot);
                    return Optional.of(spot);
                }
            }
            return Optional.empty();
        }

        protected void occupy(ParkingSpot spot) throws InterruptedException {
            Thread.sleep(pauseMillis);
            spot.setParkingSpotStatus(ParkingSpotStatus.OCCUPIED);
        }
    }

    /** No lock: both gates can see the same spot as free. */
    public static final class NoLock extends SpotAllocator {
        public NoLock(List<ParkingSpot> spots, FitRule fitRule, long pauseMillis) {
            super(spots, fitRule, pauseMillis);
        }

        public String name() {
            return "no lock";
        }

        public Optional<ParkingSpot> allocate(VehicleType type) throws InterruptedException {
            return findAndOccupy(type);
        }
    }

    /** A new lock object on every call: every caller gets its own lock, so nobody ever waits. */
    public static final class NewLockPerCall extends SpotAllocator {
        public NewLockPerCall(List<ParkingSpot> spots, FitRule fitRule, long pauseMillis) {
            super(spots, fitRule, pauseMillis);
        }

        public String name() {
            return "synchronized (new Object())";
        }

        public Optional<ParkingSpot> allocate(VehicleType type) throws InterruptedException {
            Object lock = new Object();
            synchronized (lock) {
                return findAndOccupy(type);
            }
        }
    }

    /** One shared lock for every request (the fix from class): correct, but everyone waits in one line. */
    public static final class GlobalLock extends SpotAllocator {
        private final Object spotLock = new Object();

        public GlobalLock(List<ParkingSpot> spots, FitRule fitRule, long pauseMillis) {
            super(spots, fitRule, pauseMillis);
        }

        public String name() {
            return "one shared lock (spotLock)";
        }

        public Optional<ParkingSpot> allocate(VehicleType type) throws InterruptedException {
            synchronized (spotLock) {
                return findAndOccupy(type);
            }
        }
    }

    /** One lock per vehicle type: bikes and cars stop waiting for each other -- safe only if no spot fits both. */
    public static final class PerVehicleTypeLock extends SpotAllocator {
        private final Map<VehicleType, Object> locks = new EnumMap<>(VehicleType.class);

        public PerVehicleTypeLock(List<ParkingSpot> spots, FitRule fitRule, long pauseMillis) {
            super(spots, fitRule, pauseMillis);
            for (VehicleType type : VehicleType.values()) {
                locks.put(type, new Object());
            }
        }

        public String name() {
            return "a lock per vehicle type";
        }

        public Optional<ParkingSpot> allocate(VehicleType type) throws InterruptedException {
            synchronized (locks.get(type)) {
                return findAndOccupy(type);
            }
        }
    }

    /** A lock per spot: the spot is the shared thing, so lock it and check it is still free INSIDE the lock. */
    public static final class PerSpotLock extends SpotAllocator {
        public PerSpotLock(List<ParkingSpot> spots, FitRule fitRule, long pauseMillis) {
            super(spots, fitRule, pauseMillis);
        }

        public String name() {
            return "a lock per spot";
        }

        public Optional<ParkingSpot> allocate(VehicleType type) throws InterruptedException {
            for (ParkingSpot spot : spots) {
                if (!fitRule.fits(type, spot.getVehicleType())) {
                    continue;
                }
                synchronized (spot) {
                    if (spot.getParkingSpotStatus() == ParkingSpotStatus.EMPTY) {
                        occupy(spot);
                        return Optional.of(spot);
                    }
                }
            }
            return Optional.empty();
        }
    }
}
