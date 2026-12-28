package com.scaler.BookMyShow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "seat_types")
public class SeatType extends BaseEntity {
    private String name;
}