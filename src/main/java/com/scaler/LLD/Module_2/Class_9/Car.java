package com.scaler.LLD.Module_2.Class_9;

/**
 * Composition (strong HAS-A): the Car creates its own Engine and never hands it out,
 * so the Engine can't be shared or outlive the Car.
 *
 *   Car ◆──────── Engine
 *
 * Adding a getEngine() that returns the field would break this: whoever keeps that
 * reference keeps the Engine alive after the Car is gone (see association.AssociationDemo).
 */
public class Car {
    private final Engine engine;

    public Car() {
        this.engine = new Engine();
    }

    public String start() {
        return "Car: " + engine.start();
    }
}
