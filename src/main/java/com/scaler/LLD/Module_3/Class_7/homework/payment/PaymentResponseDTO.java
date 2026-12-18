package com.scaler.LLD.Module_3.Class_7.homework.payment;

import com.scaler.LLD.Module_3.Class_7.model.enums.BillStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentStatus;

public class PaymentResponseDTO {
    private final Integer paymentId;
    private final PaymentStatus status;
    private final int amountPaid;
    private final int amountDue;
    private final BillStatus billStatus;

    public PaymentResponseDTO(Integer paymentId, PaymentStatus status, int amountPaid, int amountDue, BillStatus billStatus) {
        this.paymentId = paymentId;
        this.status = status;
        this.amountPaid = amountPaid;
        this.amountDue = amountDue;
        this.billStatus = billStatus;
    }

    @Override
    public String toString() {
        return "payment " + paymentId + " " + status + ": paid Rs " + amountPaid + " so far, due Rs " + amountDue
                + ", bill " + billStatus;
    }
}
