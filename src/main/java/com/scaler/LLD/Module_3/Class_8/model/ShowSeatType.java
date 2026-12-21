package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;

/**
 * The price of one seat type for one show (R10). One row per (show, seat type) -- not one per seat --
 * so changing the GOLD price of a show changes exactly one row. Prices are whole rupees.
 */
public class ShowSeatType extends BaseEntity {
    private final Show show;
    private final SeatType seatType;
    private int price;

    ShowSeatType(Show show, SeatType seatType, int price) {
        this.show = show;
        this.seatType = seatType;
        this.price = price;
    }

    public Show getShow() {
        return show;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
        touch();
    }
}
