package com.scaler.LLD.Module_3.Class_7.strategy.fee;

import com.scaler.LLD.Module_3.Class_7.model.Token;

import java.util.Date;

/** How much a stay costs, in whole rupees. */
public interface FeeCalculationStrategy {
    int calculateFee(Token token, Date exitTime);
}
