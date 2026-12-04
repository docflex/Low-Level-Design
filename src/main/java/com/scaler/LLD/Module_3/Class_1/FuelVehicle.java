package com.scaler.LLD.Module_3.Class_1;

/** FuelVehicle ──▷ Vehicle, FuelVehicle ┄┄▷ Fuelable, FuelVehicle ◆── FuelTank. */
public class FuelVehicle extends Vehicle implements Fuelable {
    private final FuelTank tank;

    public FuelVehicle(String name, String brand, long cost, VehicleType type, TransmissionType transmission,
                       String fuelType, double tankLitres) {
        super(name, brand, cost, type, transmission);
        this.tank = new FuelTank(fuelType, tankLitres, tankLitres * 0.1);
    }

    @Override
    public void refuel() {
        tank.fill();
        System.out.println("  " + getName() + " refuelled: " + tank);
    }

    public void drive(double litres) {
        tank.use(litres);
    }

    @Override
    protected boolean hasEnergy() {
        return !tank.isEmpty();
    }

    @Override
    protected String energyStatus() {
        return tank + (tank.onReserve() ? ", on reserve" : "");
    }
}
