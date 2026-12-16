package com.scaler.LLD.Module_3.Class_6.model;

import com.scaler.LLD.Module_3.Class_6.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_6.model.enums.PaymentStatus;

import java.time.LocalDateTime;

public class Payment extends BaseEntity {
    private PaymentMode mode;
    private PaymentStatus status;
    private String referenceNumber;
    private LocalDateTime time;
    private int amount;

    public PaymentMode getMode() {
        return mode;
    }

    public void setMode(PaymentMode mode) {
        this.mode = mode;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
