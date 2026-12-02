package com.scaler.LLD.Module_3.Class_1;

/** Plug-in Hybrid Electric Vehicle: has a charging port, so it's both Fuelable and Chargeable. */
public class PHEV extends HybridVehicle implements Fuelable, Chargeable {

    public PHEV(String name, String brand, long cost, VehicleType type, TransmissionType transmission,
                double tankLitres, double batteryKwh) {
        super(name, brand, cost, type, transmission, tankLitres, batteryKwh);
    }

    @Override
    public void refuel() {
        tank.fill();
        System.out.println("  " + getName() + " refuelled: " + tank);
    }

    @Override
    public void recharge() {
        battery.chargeFully();
        System.out.println("  " + getName() + " recharged from the plug: " + battery);
    }
}
