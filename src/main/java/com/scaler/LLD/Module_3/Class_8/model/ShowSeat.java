package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.ShowSeatStatus;

/**
 * The mapping (junction) between Show and Seat: one row per seat per show. Show and Seat are M:M,
 * and the status belongs to the pair -- so it lives here (R8: no two users book the same seat for
 * the same show).
 */
public class ShowSeat extends BaseEntity {
    private final Show show;
    private final Seat seat;
    private ShowSeatStatus status;

    ShowSeat(Show show, Seat seat, ShowSeatStatus status) {
        this.show = show;
        this.seat = seat;
        this.status = status;
    }

    public Show getShow() {
        return show;
    }

    public Seat getSeat() {
        return seat;
    }

    public ShowSeatStatus getStatus() {
        return status;
    }

    public void setStatus(ShowSeatStatus status) {
        this.status = status;
        touch();
    }
}
