package com.scaler.LLD.Module_3.Class_6.model;

import com.scaler.LLD.Module_3.Class_6.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.VehicleType;

/**
 * A spot. `floor` points back to the spot's floor (set by Floor.addSpot): one step to answer
 * "which floor is this spot on?" -- but it makes the objects a cycle, which matters when they are
 * turned into JSON (see BidirectionalRecursionDemo).
 */
public class ParkingSpot extends BaseEntity {
    private String spotNumber;
    private VehicleType vehicleType;
    private ParkingSpotStatus parkingSpotStatus;
    private Floor floor;

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }

    public Floor getFloor() {
        return floor;
    }

    void setFloor(Floor floor) {
        this.floor = floor;
    }
}
