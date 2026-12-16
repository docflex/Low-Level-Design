package com.scaler.LLD.Module_3.Class_6.dto.request;

import com.scaler.LLD.Module_3.Class_6.model.enums.VehicleType;

/**
 * What the client sends about its vehicle: only the 3 fields it actually knows. The id and the
 * audit fields belong to the server, so they simply don't exist here and can't be sent.
 */
public class VehicleRequestDTO {
    private final String ownerName;
    private final String vehicleNumber;
    private final VehicleType vehicleType;

    public VehicleRequestDTO(String ownerName, String vehicleNumber, VehicleType vehicleType) {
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
