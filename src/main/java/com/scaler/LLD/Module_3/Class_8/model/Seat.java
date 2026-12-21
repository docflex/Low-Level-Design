package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;

/**
 * A physical seat. No status and no price here: both depend on the show as well, so they live on
 * ShowSeat (status) and ShowSeatType (price).
 */
public class Seat extends BaseEntity {
    private final String seatNumber;
    private final SeatType seatType;
    private final int row;
    private final int col;

    Seat(String seatNumber, SeatType seatType, int row, int col) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.row = row;
        this.col = col;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
