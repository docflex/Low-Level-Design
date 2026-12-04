package com.scaler.LLD.Module_3.Class_1;

/**
 * Vehicle is a concept, not something you can buy as-is -- so it's abstract. It holds what EVERY
 * vehicle has (requirement 1 and 4) and the behaviour every vehicle has (start/stop).
 * refuel() and recharge() are NOT here: only some vehicles can do them, so they live in interfaces.
 */
public abstract class Vehicle {
    private final String name;
    private final String brand;
    private final long cost;
    private final VehicleType type;
    private final TransmissionType transmission;
    private boolean running;

    protected Vehicle(String name, String brand, long cost, VehicleType type, TransmissionType transmission) {
        this.name = name;
        this.brand = brand;
        this.cost = cost;
        this.type = type;
        this.transmission = transmission;
    }

    public void start() {
        if (running) {
            return;
        }
        if (!hasEnergy()) {
            throw new IllegalStateException(name + " can't start: " + energyStatus());
        }
        running = true;
        System.out.println("  " + name + " started (" + energyStatus() + ")");
    }

    public void stop() {
        running = false;
        System.out.println("  " + name + " stopped");
    }

    /** Each kind of vehicle knows where its energy comes from. */
    protected abstract boolean hasEnergy();

    protected abstract String energyStatus();

    public boolean isRunning() {
        return running;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public long getCost() {
        return cost;
    }

    public VehicleType getType() {
        return type;
    }

    public TransmissionType getTransmission() {
        return transmission;
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s, %s, Rs %,d)", brand, name, type, transmission, cost);
    }
}
