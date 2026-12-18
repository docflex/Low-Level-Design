package com.scaler.LLD.Module_3.Class_7.homework.payment;

import com.scaler.LLD.Module_3.Class_7.homework.bill.BillRepository;
import com.scaler.LLD.Module_3.Class_7.model.Bill;
import com.scaler.LLD.Module_3.Class_7.model.Payment;

public class PaymentController {
    private final PaymentService paymentService;
    private final BillRepository billRepository;

    public PaymentController(PaymentService paymentService, BillRepository billRepository) {
        this.paymentService = paymentService;
        this.billRepository = billRepository;
    }

    public PaymentResponseDTO pay(PaymentRequestDTO request) {
        Payment payment = paymentService.pay(request);
        Bill bill = billRepository.findById(request.getBillId()).orElseThrow();
        return new PaymentResponseDTO(payment.getId(), payment.getStatus(), PaymentService.amountPaid(bill),
                PaymentService.amountDue(bill), bill.getBillStatus());
    }
}
