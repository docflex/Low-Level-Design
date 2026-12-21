package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;
import com.scaler.LLD.Module_3.Class_8.model.enums.ScreenStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/** R3: a screen has many seats. It also knows its shows and the features (formats) it can play. */
public class Screen extends BaseEntity {
    private final String name;
    private final List<Seat> seats = new ArrayList<>();
    private final List<Show> shows = new ArrayList<>();
    private final List<Feature> features;
    private ScreenStatus status = ScreenStatus.OPERATIONAL;

    Screen(String name, List<Feature> features) {
        this.name = name;
        this.features = List.copyOf(features);
    }

    public Seat addSeat(String seatNumber, SeatType seatType, int row, int col) {
        Seat seat = new Seat(seatNumber, seatType, row, col);
        seats.add(seat);
        return seat;
    }

    void addShow(Show show) {
        shows.add(show);
    }

    /** The seat types this screen actually has -- each one needs a price for every show (R10). */
    public Set<SeatType> getSeatTypes() {
        Set<SeatType> types = EnumSet.noneOf(SeatType.class);
        seats.forEach(seat -> types.add(seat.getSeatType()));
        return types;
    }

    public String getName() {
        return name;
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }

    public List<Show> getShows() {
        return Collections.unmodifiableList(shows);
    }

    public List<Feature> getFeatures() {
        return features;
    }

    public ScreenStatus getStatus() {
        return status;
    }

    public void setStatus(ScreenStatus status) {
        this.status = status;
        touch();
    }
}
