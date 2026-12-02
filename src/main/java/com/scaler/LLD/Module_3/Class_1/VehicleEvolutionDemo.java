package com.scaler.LLD.Module_3.Class_1;

import java.util.ArrayList;
import java.util.List;

/**
 * The designs you'd reach for first, and why each one breaks:
 *  1. One Vehicle class with refuel() AND recharge()  -> an EV's refuel() compiles and fails at run time
 *  2. refuel() on the parent (Vehicle implements Fuelable) -> every EV inherits a refuel() it can't do
 *  3. A hybrid that "just implements both"             -> an HEV gets a recharge() for a plug it doesn't have
 *  4. boolean isAutomatic                              -> a third kind of transmission needs a second flag
 */
public class VehicleEvolutionDemo {

    // ---------- 1. One class for everything ----------
    static class AnyVehicle {
        private final String name;
        private final String fuelType;   // "PETROL", "ELECTRIC", "HYBRID"

        AnyVehicle(String name, String fuelType) {
            this.name = name;
            this.fuelType = fuelType;
        }

        void refuel() {
            if (fuelType.equals("ELECTRIC")) {
                throw new UnsupportedOperationException(name + " is electric -- it has no fuel tank");
            }
            System.out.println("  " + name + " refuelled");
        }

        void recharge() {
            if (fuelType.equals("PETROL")) {
                throw new UnsupportedOperationException(name + " runs on petrol -- it has no charging port");
            }
            System.out.println("  " + name + " recharged");
        }
    }

    // ---------- 2. The behaviour on the parent ----------
    abstract static class FuelableVehicle implements Fuelable {
    }

    static class ParentRefuelEV extends FuelableVehicle {
        @Override
        public void refuel() {
            throw new UnsupportedOperationException("an EV has no fuel tank");
        }
    }

    // ---------- 3. A hybrid that implements both, for every hybrid ----------
    static class AnyHybrid implements Fuelable, Chargeable {
        private final String name;

        AnyHybrid(String name) {
            this.name = name;
        }

        @Override
        public void refuel() {
            System.out.println("  " + name + " refuelled");
        }

        @Override
        public void recharge() {
            System.out.println("  " + name + " \"recharged\" -- but this car has no charging port");
        }
    }

    // ---------- 4. Flags instead of an enum ----------
    record FlagTransmission(boolean isAutomatic, boolean isCvt) {
    }

    public static void main(String[] args) {
        System.out.println("=== 1. One Vehicle class with both refuel() and recharge() ===");
        AnyVehicle ev = new AnyVehicle("Nexon EV", "ELECTRIC");
        try {
            ev.refuel();   // compiles fine -- the mistake only shows up when the program runs
        } catch (UnsupportedOperationException e) {
            System.out.println("  run-time failure: " + e.getMessage());
        }
        System.out.println("  with interfaces, ElectricVehicle has no refuel() -- the same call doesn't compile");

        System.out.println("\n=== 2. Fuelable on the parent: every child inherits refuel() ===");
        Fuelable fuelable = new ParentRefuelEV();
        System.out.println("  an EV is Fuelable? " + (fuelable instanceof Fuelable) + " -- the type now lies");
        try {
            fuelable.refuel();
        } catch (UnsupportedOperationException e) {
            System.out.println("  run-time failure: " + e.getMessage());
        }

        System.out.println("\n=== 3. One hybrid class that implements both interfaces ===");
        AnyHybrid hev = new AnyHybrid("Hyryder Hybrid (no plug)");
        hev.recharge();
        Vehicle fixedHev = new HEV("Hyryder Hybrid", "Toyota", 1_800_000, VehicleType.CAR, TransmissionType.AUTOMATIC, 45, 0.76);
        Vehicle fixedPhev = new PHEV("Outlander PHEV", "Mitsubishi", 4_000_000, VehicleType.CAR, TransmissionType.AUTOMATIC, 56, 20);
        System.out.println("  fix: split the hybrid -- HEV is Chargeable? " + (fixedHev instanceof Chargeable)
                + ", PHEV is Chargeable? " + (fixedPhev instanceof Chargeable));

        System.out.println("\n=== 4. boolean flags vs an enum for the transmission ===");
        List<FlagTransmission> all = new ArrayList<>();
        for (boolean automatic : new boolean[]{false, true}) {
            for (boolean cvt : new boolean[]{false, true}) {
                all.add(new FlagTransmission(automatic, cvt));
            }
        }
        for (FlagTransmission t : all) {
            String meaning = !t.isAutomatic() && !t.isCvt() ? "manual"
                    : t.isAutomatic() && !t.isCvt() ? "automatic"
                    : t.isAutomatic() ? "CVT" : "INVALID: a manual CVT?";
            System.out.println("  isAutomatic=" + t.isAutomatic() + ", isCvt=" + t.isCvt() + " -> " + meaning);
        }
        System.out.println("  2 flags = " + all.size() + " combinations for 3 real types; the enum has exactly "
                + TransmissionType.values().length + " values today and gets one more constant for CVT");
    }
}
