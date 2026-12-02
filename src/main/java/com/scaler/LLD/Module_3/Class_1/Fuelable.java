package com.scaler.LLD.Module_3.Class_1;

/** Only vehicles that can take fuel implement this, so refuel() can't even be called on the others. */
public interface Fuelable {
    void refuel();
}
