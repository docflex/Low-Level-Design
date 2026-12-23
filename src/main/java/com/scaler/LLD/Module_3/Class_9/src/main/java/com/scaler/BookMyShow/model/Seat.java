package com.scaler.BookMyShow.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/** ROW and COLUMN are SQL keywords (COLUMN is reserved in MySQL), so the columns get safe names. */
@Getter
@Setter
@Entity
@Table(name = "seats")
public class Seat extends BaseEntity {
    private String number;

    @Column(name = "row_no")
    private int row;

    @Column(name = "column_no")
    private int column;

    @ManyToOne
    @JoinColumn(name = "seat_type_id")
    private SeatType type;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;
}
