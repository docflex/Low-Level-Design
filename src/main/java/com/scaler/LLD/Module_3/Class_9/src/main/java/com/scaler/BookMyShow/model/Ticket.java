package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.model.enums.TicketStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Ticket M:M ShowSeat: over time one ShowSeat can appear on several tickets (one cancelled, one
 * confirmed), so the link lives in its own join table. Amount is in whole rupees.
 */
@Getter
@Setter
@Entity
@Table(name = "tickets")
public class Ticket extends BaseEntity {
    private String number;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    private int amount;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
            name = "ticket_show_seats",
            joinColumns = @JoinColumn(name = "ticket_id"),
            inverseJoinColumns = @JoinColumn(name = "show_seat_id")
    )
    private List<ShowSeat> seats = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

    @OneToMany(mappedBy = "ticket")
    private List<Payment> payments = new ArrayList<>();
}
