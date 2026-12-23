package com.scaler.BookMyShow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

/** The price of one seat type for one show, in whole rupees. */
@Getter
@Setter
@Entity
@Table(name = "show_seat_types", uniqueConstraints = @UniqueConstraint(columnNames = {"show_id", "seat_type_id"}))
public class ShowSeatType extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

    @ManyToOne
    @JoinColumn(name = "seat_type_id")
    private SeatType type;

    private int price;
}
