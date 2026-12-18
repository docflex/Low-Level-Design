package com.scaler.LLD.Module_3.Class_7.model;

import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingLotStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_7.strategy.fee.FeeCalculationStrategy;
import com.scaler.LLD.Module_3.Class_7.strategy.slot.SlotAssignmentStrategy;

import java.util.List;

public class ParkingLot extends BaseEntity {
    private List<Floor> floors;
    private List<Gate> gates;
    private FeeCalculationStrategy feeCalculationStrategy;
    private SlotAssignmentStrategy slotAssignmentStrategy;
    private ParkingLotStatus parkingLotStatus;
    private List<VehicleType> allowedVehicleTypes;
}
