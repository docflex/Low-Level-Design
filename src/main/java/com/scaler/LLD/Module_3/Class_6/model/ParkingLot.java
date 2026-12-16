package com.scaler.LLD.Module_3.Class_6.model;

import com.scaler.LLD.Module_3.Class_6.model.enums.ParkingLotStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_6.strategy.fee.FeeCalculationStrategy;
import com.scaler.LLD.Module_3.Class_6.strategy.slot.SlotAssignmentStrategy;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot extends BaseEntity {

    private List<Floor> floors = new ArrayList<>();
    private List<Gate> gates = new ArrayList<>();
    private ParkingLotStatus parkingLotStatus;
    private SlotAssignmentStrategy slotAssignmentStrategy;
    private FeeCalculationStrategy feeCalculationStrategy;
    private List<VehicleType> allowedVehicleTypes = new ArrayList<>();

    public List<Floor> getFloors() {
        return floors;
    }

    public void setFloors(List<Floor> floors) {
        this.floors = floors;
    }

    public List<Gate> getGates() {
        return gates;
    }

    public void setGates(List<Gate> gates) {
        this.gates = gates;
    }

    public ParkingLotStatus getParkingLotStatus() {
        return parkingLotStatus;
    }

    public void setParkingLotStatus(ParkingLotStatus parkingLotStatus) {
        this.parkingLotStatus = parkingLotStatus;
    }

    public SlotAssignmentStrategy getSlotAssignmentStrategy() {
        return slotAssignmentStrategy;
    }

    public void setSlotAssignmentStrategy(SlotAssignmentStrategy slotAssignmentStrategy) {
        this.slotAssignmentStrategy = slotAssignmentStrategy;
    }

    public FeeCalculationStrategy getFeeCalculationStrategy() {
        return feeCalculationStrategy;
    }

    public void setFeeCalculationStrategy(FeeCalculationStrategy feeCalculationStrategy) {
        this.feeCalculationStrategy = feeCalculationStrategy;
    }

    public List<VehicleType> getAllowedVehicleTypes() {
        return allowedVehicleTypes;
    }

    public void setAllowedVehicleTypes(List<VehicleType> allowedVehicleTypes) {
        this.allowedVehicleTypes = allowedVehicleTypes;
    }
}
