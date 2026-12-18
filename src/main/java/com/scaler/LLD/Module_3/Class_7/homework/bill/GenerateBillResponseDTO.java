package com.scaler.LLD.Module_3.Class_7.homework.bill;

public class GenerateBillResponseDTO {
    private final Integer billId;
    private final int amount;
    private final long minutesParked;
    private final String exitGate;

    public GenerateBillResponseDTO(Integer billId, int amount, long minutesParked, String exitGate) {
        this.billId = billId;
        this.amount = amount;
        this.minutesParked = minutesParked;
        this.exitGate = exitGate;
    }

    public Integer getBillId() {
        return billId;
    }

    public int getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "bill " + billId + ": Rs " + amount + " for " + minutesParked + " minutes, exit gate " + exitGate;
    }
}
