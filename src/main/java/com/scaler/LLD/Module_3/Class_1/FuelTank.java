package com.scaler.LLD.Module_3.Class_1;

/** Part of a fuel-powered vehicle (composition: created by the vehicle, never handed out). */
public class FuelTank {
    private final String fuelType;
    private final double capacityLitres;
    private final double reserveLitres;
    private double levelLitres;

    public FuelTank(String fuelType, double capacityLitres, double reserveLitres) {
        this.fuelType = fuelType;
        this.capacityLitres = capacityLitres;
        this.reserveLitres = reserveLitres;
    }

    public void fill() {
        levelLitres = capacityLitres;
    }

    public void use(double litres) {
        levelLitres = Math.max(0, levelLitres - litres);
    }

    public boolean isEmpty() {
        return levelLitres == 0;
    }

    public boolean onReserve() {
        return levelLitres <= reserveLitres;
    }

    @Override
    public String toString() {
        return String.format("%s tank %.0f/%.0f L", fuelType, levelLitres, capacityLitres);
    }
}
