package com.scaler.LLD.Module_3.Class_1.detachable;

import com.scaler.LLD.Module_3.Class_1.Battery;

/**
 * Built-in battery (ElectricVehicle) = composition: the vehicle creates it and nobody else can reach it.
 * Detachable battery (ElectricScooter) = aggregation: the same battery moves between scooters and
 * outlives each of them.
 */
public class BatterySwapDemo {
    public static void main(String[] args) {
        Battery b1 = new Battery("B1", 3);
        Battery b2 = new Battery("B2", 3);
        b1.chargeFully();
        b2.chargeFully();

        System.out.println("=== 1. Two scooters, batteries handed in from outside ===");
        ElectricScooter scooterA = new ElectricScooter("Scooter A", "Ather", 150_000, b1);
        scooterA.start();
        scooterA.ride(3);
        scooterA.stop();

        System.out.println("\n=== 2. Swap the empty battery at a swap station ===");
        Battery empty = scooterA.swapBattery(b2);
        System.out.println("  " + empty.getId() + " still exists after leaving Scooter A: " + empty);

        System.out.println("\n=== 3. The same battery goes into another scooter ===");
        empty.chargeFully();
        ElectricScooter scooterB = new ElectricScooter("Scooter B", "Ather", 150_000, empty);
        scooterB.start();
        scooterB.stop();

        System.out.println("\n=== 4. Scooter A is scrapped -- its batteries live on ===");
        scooterA = null;
        System.out.println("  B1 is in Scooter B (" + empty + "), B2 can go back to the station: " + b2);
        System.out.println("  that independence is what makes it aggregation, not composition");
    }
}
