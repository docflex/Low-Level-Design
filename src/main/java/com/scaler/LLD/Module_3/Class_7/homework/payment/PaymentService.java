package com.scaler.LLD.Module_3.Class_7.homework.payment;

import com.scaler.LLD.Module_3.Class_7.homework.bill.BillRepository;
import com.scaler.LLD.Module_3.Class_7.model.Bill;
import com.scaler.LLD.Module_3.Class_7.model.Payment;
import com.scaler.LLD.Module_3.Class_7.model.enums.BillStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentStatus;

import java.time.Clock;
import java.util.Date;
import java.util.UUID;

/** Payment: bill id + amount + mode in. Partial payments add up; the bill is PAID when nothing is due. */
public class PaymentService {
    private final BillRepository billRepository;
    private final PaymentRepository paymentRepository;
    private final Clock clock;

    public PaymentService(BillRepository billRepository, PaymentRepository paymentRepository, Clock clock) {
        this.billRepository = billRepository;
        this.paymentRepository = paymentRepository;
        this.clock = clock;
    }

    public Payment pay(PaymentRequestDTO request) {
        if (request == null || request.getMode() == null) {
            throw new IllegalArgumentException("Bill id, amount and payment mode are required");
        }
        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be more than Rs 0");
        }
        Bill bill = billRepository.findById(request.getBillId())
                .orElseThrow(() -> new IllegalArgumentException("Unknown bill " + request.getBillId()));

        synchronized (bill) {
            if (bill.getBillStatus() == BillStatus.PAID) {
                throw new IllegalStateException("Bill " + bill.getId() + " is already paid");
            }
            int due = amountDue(bill);
            if (request.getAmount() > due) {
                throw new IllegalArgumentException("Rs " + request.getAmount() + " is more than the Rs " + due + " due");
            }
            String reference = request.getMode() == PaymentMode.CASH ? null : "UPI-" + UUID.randomUUID().toString().substring(0, 8);
            Payment payment = paymentRepository.save(new Payment(request.getMode(), PaymentStatus.SUCCESS, reference,
                    Date.from(clock.instant()), request.getAmount()));
            bill.getPayments().add(payment);
            if (amountDue(bill) == 0) {
                bill.setBillStatus(BillStatus.PAID);
            }
            billRepository.save(bill);
            return payment;
        }
    }

    public static int amountPaid(Bill bill) {
        return bill.getPayments().stream().filter(p -> p.getStatus() == PaymentStatus.SUCCESS).mapToInt(Payment::getAmount).sum();
    }

    public static int amountDue(Bill bill) {
        return bill.getAmount() - amountPaid(bill);
    }
}
