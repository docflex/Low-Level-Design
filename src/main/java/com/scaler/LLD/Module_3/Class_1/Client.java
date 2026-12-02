package com.scaler.LLD.Module_3.Class_1;

import java.util.List;

/**
 * Design a Vehicle -- the final design from class, driven from a hard-coded main() (the interaction
 * mode agreed for this problem; nothing is persisted).
 *
 * Requirements:
 *  1. A vehicle has a name, brand, cost and type
 *  2. Electric, fuel-based and hybrid vehicles
 *  3. start() / stop() for all; refuel() / recharge() only where applicable
 *  4. Transmission type: manual or automatic
 * Clarified: a plug-in hybrid (PHEV) can be refuelled AND recharged; a hybrid without a plug (HEV)
 * can only be refuelled.
 */
public class Client {
    public static void main(String[] args) {
        FuelVehicle swift = new FuelVehicle("Swift", "Maruti", 750_000, VehicleType.CAR, TransmissionType.MANUAL, "petrol", 37);
        ElectricVehicle nexon = new ElectricVehicle("Nexon EV", "Tata", 1_450_000, VehicleType.CAR, 40.5);
        PHEV outlander = new PHEV("Outlander PHEV", "Mitsubishi", 4_000_000, VehicleType.CAR, TransmissionType.AUTOMATIC, 56, 20);
        HEV hyryder = new HEV("Hyryder Hybrid", "Toyota", 1_800_000, VehicleType.CAR, TransmissionType.AUTOMATIC, 45, 0.76);
        List<Vehicle> garage = List.of(swift, nexon, outlander, hyryder);

        System.out.println("=== 1. The vehicles (requirements 1, 2, 4) ===");
        for (Vehicle v : garage) {
            System.out.printf("  %-60s fuelable=%-5b chargeable=%b%n", v, v instanceof Fuelable, v instanceof Chargeable);
        }

        System.out.println("\n=== 2. A vehicle with no energy can't start ===");
        try {
            nexon.start();
        } catch (IllegalStateException e) {
            System.out.println("  " + e.getMessage());
        }

        System.out.println("\n=== 3. Refuel every vehicle that can be refuelled ===");
        for (Vehicle v : garage) {
            if (v instanceof Fuelable fuelable) {
                fuelable.refuel();
            } else {
                System.out.println("  " + v.getName() + ": not Fuelable -- there is no refuel() to call");
            }
        }

        System.out.println("\n=== 4. Recharge every vehicle that can be plugged in ===");
        for (Vehicle v : garage) {
            if (v instanceof Chargeable chargeable) {
                chargeable.recharge();
            } else {
                System.out.println("  " + v.getName() + ": not Chargeable -- no plug");
            }
        }
        System.out.println("  ...but the HEV's battery still charges, through regenerative braking:");
        hyryder.brake();

        System.out.println("\n=== 5. start() and stop() work the same for every vehicle (requirement 3) ===");
        for (Vehicle v : garage) {
            v.start();
            v.stop();
        }
    }
}
