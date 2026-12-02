package com.scaler.LLD.Module_3.Class_1;

/**
 * Part of an electric or hybrid vehicle. Built-in, it's composition; a detachable battery that can
 * move between vehicles makes it aggregation (see detachable.BatterySwapDemo).
 */
public class Battery {
    private final String id;
    private final double capacityKwh;
    private double chargeKwh;

    public Battery(String id, double capacityKwh) {
        this.id = id;
        this.capacityKwh = capacityKwh;
    }

    public void chargeFully() {
        chargeKwh = capacityKwh;
    }

    public void charge(double kwh) {
        chargeKwh = Math.min(capacityKwh, chargeKwh + kwh);
    }

    public void use(double kwh) {
        chargeKwh = Math.max(0, chargeKwh - kwh);
    }

    public boolean isEmpty() {
        return chargeKwh == 0;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("battery %s %.2f/%.2f kWh", id, chargeKwh, capacityKwh);
    }
}
