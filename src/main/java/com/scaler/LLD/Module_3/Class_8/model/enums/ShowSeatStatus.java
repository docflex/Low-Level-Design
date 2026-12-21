package com.scaler.LLD.Module_3.Class_8.model.enums;

/**
 * The status of one seat FOR ONE SHOW. It lives on ShowSeat, not on Seat: seat A1 can be BOOKED
 * for the 6 PM show and AVAILABLE for the 9 PM show at the same time.
 */
public enum ShowSeatStatus {
    AVAILABLE,
    BLOCKED,
    BOOKED
}
