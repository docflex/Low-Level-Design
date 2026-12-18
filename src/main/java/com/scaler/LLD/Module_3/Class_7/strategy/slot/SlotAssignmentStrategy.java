package com.scaler.LLD.Module_3.Class_7.strategy.slot;

import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;

import java.util.List;
import java.util.Optional;

public interface SlotAssignmentStrategy {
    Optional<ParkingSpot> assignSpot(List<ParkingSpot> spots, VehicleType vehicleType);
}
