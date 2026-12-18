package com.scaler.LLD.Module_3.Class_7.model;

import java.util.Date;

public class Token extends BaseEntity {
    private String tokenNumber;
    private Date entryTime;
    private Vehicle vehicle; // GET FROM CLIENT
    private ParkingSpot assignedSpot;
    private Floor parkingFloor;
    private Gate entryGate; // GET FROM CLIENT
    private Operator operator;

    public Token(String tokenNumber, Date entryTime, Vehicle vehicle, ParkingSpot assignedSpot, Floor parkingFloor, Gate entryGate, Operator operator) {
        this.tokenNumber = tokenNumber;
        this.entryTime = entryTime;
        this.vehicle = vehicle;
        this.assignedSpot = assignedSpot;
        this.parkingFloor = parkingFloor;
        this.entryGate = entryGate;
        this.operator = operator;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getAssignedSpot() {
        return assignedSpot;
    }

    public void setAssignedSpot(ParkingSpot assignedSpot) {
        this.assignedSpot = assignedSpot;
    }

    public Floor getParkingFloor() {
        return parkingFloor;
    }

    public void setParkingFloor(Floor parkingFloor) {
        this.parkingFloor = parkingFloor;
    }

    public Gate getEntryGate() {
        return entryGate;
    }

    public void setEntryGate(Gate entryGate) {
        this.entryGate = entryGate;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }
}
