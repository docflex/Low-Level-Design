package com.scaler.LLD.Module_3.Class_6.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A floor and its spots. Floor -> spots and ParkingSpot -> floor are the two ends of one bidirectional
 * relationship; addSpot() sets both, so they can't disagree.
 */
public class Floor extends BaseEntity {
    private String floorNumber;
    private List<ParkingSpot> spots = new ArrayList<>();

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
        spot.setFloor(this);
    }

    public String getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(String floorNumber) {
        this.floorNumber = floorNumber;
    }

    public List<ParkingSpot> getSpots() {
        return Collections.unmodifiableList(spots);
    }
}
