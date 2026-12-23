package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.model.enums.PaymentGateway;
import com.scaler.BookMyShow.model.enums.PaymentMode;
import com.scaler.BookMyShow.model.enums.PaymentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/** One payment towards a ticket (partial payments: a ticket has many). Amount is in whole rupees. */
@Getter
@Setter
@Entity
@Table(name = "payments")
public class Payment extends BaseEntity {
    private int amount;

    @Enumerated(EnumType.STRING)
    private PaymentMode mode;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentGateway gateway;

    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;
}
