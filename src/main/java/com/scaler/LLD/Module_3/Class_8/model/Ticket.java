package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.TicketStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** R5: a ticket is for a show -- the seats (ShowSeats) one user booked in one go, up to 10 (R7). */
public class Ticket extends BaseEntity {
    private final User user;
    private final Show show;
    private final List<ShowSeat> showSeats;
    private final int amount;
    private TicketStatus status = TicketStatus.PENDING;
    private final List<Payment> payments = new ArrayList<>();

    public Ticket(User user, Show show, List<ShowSeat> showSeats, int amount) {
        this.user = user;
        this.show = show;
        this.showSeats = List.copyOf(showSeats);
        this.amount = amount;
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
        touch();
    }

    public int amountPaid() {
        return payments.stream()
                .filter(payment -> payment.getStatus() == PaymentStatus.SUCCESS)
                .mapToInt(Payment::getAmount)
                .sum();
    }

    public int amountDue() {
        return amount - amountPaid();
    }

    public User getUser() {
        return user;
    }

    public Show getShow() {
        return show;
    }

    public List<ShowSeat> getShowSeats() {
        return showSeats;
    }

    public int getAmount() {
        return amount;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
        touch();
    }

    public List<Payment> getPayments() {
        return Collections.unmodifiableList(payments);
    }
}
