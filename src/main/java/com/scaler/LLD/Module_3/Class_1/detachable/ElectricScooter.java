package com.scaler.LLD.Module_3.Class_1.detachable;

import com.scaler.LLD.Module_3.Class_1.Battery;
import com.scaler.LLD.Module_3.Class_1.Chargeable;
import com.scaler.LLD.Module_3.Class_1.TransmissionType;
import com.scaler.LLD.Module_3.Class_1.Vehicle;
import com.scaler.LLD.Module_3.Class_1.VehicleType;

/**
 * A detachable battery: it's created outside the scooter, passed in, and can be swapped out and put
 * into another scooter. The battery exists independently of any one scooter -> aggregation:
 *
 *   ElectricScooter ◇──── Battery
 */
public class ElectricScooter extends Vehicle implements Chargeable {
    private Battery battery;

    public ElectricScooter(String name, String brand, long cost, Battery battery) {
        super(name, brand, cost, VehicleType.BIKE, TransmissionType.AUTOMATIC);
        this.battery = battery;
    }

    /** Hands the old battery back (it lives on) and takes a fresh one. */
    public Battery swapBattery(Battery fresh) {
        Battery old = battery;
        battery = fresh;
        System.out.println("  " + getName() + ": swapped out " + old.getId() + ", now running on " + fresh);
        return old;
    }

    public void ride(double kwh) {
        battery.use(kwh);
    }

    @Override
    public void recharge() {
        battery.chargeFully();
        System.out.println("  " + getName() + " recharged: " + battery);
    }

    @Override
    protected boolean hasEnergy() {
        return !battery.isEmpty();
    }

    @Override
    protected String energyStatus() {
        return battery.toString();
    }
}
