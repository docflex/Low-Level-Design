package com.scaler.LLD.Module_3.Class_7.model;

import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentStatus;

import java.util.Date;

public class Payment extends BaseEntity {
    private PaymentMode mode;
    private PaymentStatus status;
    private String referenceNumber;
    private Date time;
    private int amount;

    public Payment(PaymentMode mode, PaymentStatus status, String referenceNumber, Date time, int amount) {
        this.mode = mode;
        this.status = status;
        this.referenceNumber = referenceNumber;
        this.time = time;
        this.amount = amount;
    }

    public PaymentMode getMode() {
        return mode;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public Date getTime() {
        return time;
    }

    public int getAmount() {
        return amount;
    }
}
