package com.scaler.LLD.Module_3.Class_1;

/**
 * Hybrid Electric Vehicle (no plug): only Fuelable. It still HAS a battery (composition), but having
 * a battery doesn't make it Chargeable -- there is no way to plug it in.
 */
public class HEV extends HybridVehicle implements Fuelable {

    public HEV(String name, String brand, long cost, VehicleType type, TransmissionType transmission,
               double tankLitres, double batteryKwh) {
        super(name, brand, cost, type, transmission, tankLitres, batteryKwh);
    }

    @Override
    public void refuel() {
        tank.fill();
        System.out.println("  " + getName() + " refuelled: " + tank);
    }
}
