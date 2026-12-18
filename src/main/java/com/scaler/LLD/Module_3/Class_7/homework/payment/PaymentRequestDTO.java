package com.scaler.LLD.Module_3.Class_7.homework.payment;

import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentMode;

public class PaymentRequestDTO {
    private final Integer billId;
    private final int amount;
    private final PaymentMode mode;

    public PaymentRequestDTO(Integer billId, int amount, PaymentMode mode) {
        this.billId = billId;
        this.amount = amount;
        this.mode = mode;
    }

    public Integer getBillId() {
        return billId;
    }

    public int getAmount() {
        return amount;
    }

    public PaymentMode getMode() {
        return mode;
    }
}
