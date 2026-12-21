package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentStatus;

import java.time.LocalDateTime;

/** One online payment (R11); a ticket can have several (partial payments, R12). Whole rupees. */
public class Payment extends BaseEntity {
    private final int amount;
    private final PaymentMode mode;
    private final PaymentStatus status;
    private final String referenceNumber;
    private final LocalDateTime time;

    public Payment(int amount, PaymentMode mode, PaymentStatus status, String referenceNumber, LocalDateTime time) {
        this.amount = amount;
        this.mode = mode;
        this.status = status;
        this.referenceNumber = referenceNumber;
        this.time = time;
    }

    public int getAmount() {
        return amount;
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

    public LocalDateTime getTime() {
        return time;
    }
}
