package com.scaler.BookMyShow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/** A table, not an enum: theatres name their seat classes differently, and names change. */
@Getter
@Setter
@Entity
@Table(name = "seat_types")
public class SeatType extends BaseEntity {
    private String name;
}
