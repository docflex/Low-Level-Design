package com.scaler.LLD.Module_3.Class_6.model;

import com.scaler.LLD.Module_3.Class_6.model.enums.VehicleType;

/** An entity like the others, so it extends BaseEntity: 3 fields of its own + 5 inherited ones. */
public class Vehicle extends BaseEntity {
    private String ownerName;
    private String vehicleNumber;
    private VehicleType vehicleType;

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}
