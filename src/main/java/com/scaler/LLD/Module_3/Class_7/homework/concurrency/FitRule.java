package com.scaler.LLD.Module_3.Class_7.homework.concurrency;

import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;

import java.util.Map;

/** Which spots a vehicle may use: only its own type, or any spot at least its size (a bike fits a car spot). */
public enum FitRule {
    EXACT,
    BY_SIZE;

    private static final Map<VehicleType, Integer> SIZE = Map.of(
            VehicleType.TWO_WHEELER, 2, VehicleType.THREE_WHEELER, 3, VehicleType.FOUR_WHEELER, 4);

    public boolean fits(VehicleType vehicle, VehicleType spot) {
        return this == EXACT ? vehicle == spot : SIZE.get(vehicle) <= SIZE.get(spot);
    }
}
