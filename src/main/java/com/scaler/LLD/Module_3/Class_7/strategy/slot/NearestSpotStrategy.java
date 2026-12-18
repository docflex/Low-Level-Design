package com.scaler.LLD.Module_3.Class_7.strategy.slot;

import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;

import java.util.List;
import java.util.Optional;

public class NearestSpotStrategy implements SlotAssignmentStrategy {
    @Override
    public Optional<ParkingSpot> assignSpot(List<ParkingSpot> spots, VehicleType vehicleType) {
        return spots.stream()
                .filter(spot ->
                        spot.getVehicleType().equals(vehicleType) &&
                        spot.getParkingSpotStatus().equals(ParkingSpotStatus.EMPTY))
                .findFirst();
    }
}
