package com.scaler.LLD.Module_3.Class_7.homework.bill;

import com.scaler.LLD.Module_3.Class_7.model.Token;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_7.strategy.fee.FeeCalculationStrategy;

import java.time.Duration;
import java.util.Date;
import java.util.EnumMap;
import java.util.Map;

/** A rate per vehicle type for every STARTED hour (2h 40m = 3 hours; even 5 minutes = 1 hour). */
public class HourlyFeeStrategy implements FeeCalculationStrategy {
    private final Map<VehicleType, Integer> ratePerHour;

    public HourlyFeeStrategy(Map<VehicleType, Integer> ratePerHour) {
        this.ratePerHour = new EnumMap<>(ratePerHour);
    }

    @Override
    public int calculateFee(Token token, Date exitTime) {
        VehicleType type = token.getVehicle().getVehicleType();
        Integer rate = ratePerHour.get(type);
        if (rate == null) {
            throw new IllegalStateException("No hourly rate for " + type);
        }
        long minutes = Duration.between(token.getEntryTime().toInstant(), exitTime.toInstant()).toMinutes();
        long startedHours = Math.max(1, (minutes + 59) / 60);
        return Math.toIntExact(startedHours * rate);
    }
}
