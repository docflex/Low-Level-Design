package com.scaler.LLD.Module_3.Class_7.model;

import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;

public class Vehicle extends BaseEntity {
    private String ownerName;
    private String vehicleNumber;
    private VehicleType vehicleType;

    public Vehicle(String ownerName, String vehicleNumber, VehicleType vehicleType) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
