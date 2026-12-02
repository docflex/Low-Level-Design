package com.scaler.LLD.Module_3.Class_1;

/**
 * Every hybrid has BOTH a fuel tank and a battery (two compositions), but not every hybrid can be
 * plugged in -- so HybridVehicle doesn't implement Chargeable itself. Its children decide:
 *   PHEV (plug-in hybrid): Fuelable + Chargeable
 *   HEV  (hybrid):         Fuelable only -- its battery charges from the engine and regenerative braking
 */
public abstract class HybridVehicle extends Vehicle {
    protected final FuelTank tank;
    protected final Battery battery;

    protected HybridVehicle(String name, String brand, long cost, VehicleType type, TransmissionType transmission,
                            double tankLitres, double batteryKwh) {
        super(name, brand, cost, type, transmission);
        this.tank = new FuelTank("petrol", tankLitres, tankLitres * 0.1);
        this.battery = new Battery(name + "-pack", batteryKwh);
    }

    /** Regenerative braking: braking energy goes back into the battery, no plug needed. */
    public void brake() {
        battery.charge(0.5);
        System.out.println("  " + getName() + " braked, regenerative charge: " + battery);
    }

    public void drive(double litres) {
        tank.use(litres);
    }

    @Override
    protected boolean hasEnergy() {
        return !tank.isEmpty() || !battery.isEmpty();
    }

    @Override
    protected String energyStatus() {
        return tank + ", " + battery;
    }
}
