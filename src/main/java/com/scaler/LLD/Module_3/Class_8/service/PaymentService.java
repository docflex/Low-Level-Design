package com.scaler.LLD.Module_3.Class_8.service;

import com.scaler.LLD.Module_3.Class_8.model.Payment;
import com.scaler.LLD.Module_3.Class_8.model.Ticket;
import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.ShowSeatStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.TicketStatus;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

/** Online payments only (R11), in as many parts as the user likes (R12). Fully paid -> ticket CONFIRMED. */
public class PaymentService {
    private final AtomicInteger nextReference = new AtomicInteger(1000);

    public Payment pay(Ticket ticket, int amount, PaymentMode mode) {
        if (mode == null) {
            throw new IllegalArgumentException("Pick an online payment mode");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be more than Rs 0");
        }
        synchronized (ticket) {
            if (ticket.getStatus() != TicketStatus.PENDING) {
                throw new IllegalStateException("Ticket " + ticket.getId() + " is already " + ticket.getStatus());
            }
            if (amount > ticket.amountDue()) {
                throw new IllegalArgumentException("Rs " + amount + " is more than the Rs " + ticket.amountDue() + " due");
            }
            Payment payment = new Payment(amount, mode, PaymentStatus.SUCCESS,
                    mode + "-" + nextReference.incrementAndGet(), LocalDateTime.now());
            ticket.addPayment(payment);
            if (ticket.amountDue() == 0) {
                ticket.setStatus(TicketStatus.CONFIRMED);
                synchronized (ticket.getShow()) {   // every seat status change for a show happens under the show's lock
                    ticket.getShowSeats().forEach(showSeat -> showSeat.setStatus(ShowSeatStatus.BOOKED));
                }
            }
            return payment;
        }
    }
}
