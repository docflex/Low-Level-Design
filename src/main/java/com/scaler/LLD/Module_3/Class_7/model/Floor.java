package com.scaler.LLD.Module_3.Class_7.model;

import com.scaler.LLD.Module_3.Class_7.model.enums.FloorStatus;

import java.util.List;

public class Floor extends BaseEntity {
    private String floorName;
    private List<ParkingSpot> spots;
    private FloorStatus floorStatus;

    public String getFloorName() {
        return floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    public List<ParkingSpot> getSpots() {
        return spots;
    }

    public void setSpots(List<ParkingSpot> spots) {
        this.spots = spots;
    }

    public FloorStatus getFloorStatus() {
        return floorStatus;
    }

    public void setFloorStatus(FloorStatus floorStatus) {
        this.floorStatus = floorStatus;
    }
}
