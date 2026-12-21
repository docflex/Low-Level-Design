package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;
import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;
import com.scaler.LLD.Module_3.Class_8.model.enums.ShowSeatStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.ShowStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * R6: a show is a movie, a start and end time, and a screen. Users never book a movie -- they book
 * seats for a show (R5). When a show is created it gets one ShowSeat per seat of its screen (status)
 * and one ShowSeatType per seat type (price).
 */
public class Show extends BaseEntity {
    private final Movie movie;
    private final Screen screen;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final Feature feature;
    private ShowStatus status = ShowStatus.SCHEDULED;
    private final List<ShowSeat> showSeats = new ArrayList<>();
    private final List<ShowSeatType> showSeatTypes = new ArrayList<>();

    private Show(Movie movie, Screen screen, LocalDateTime startTime, LocalDateTime endTime, Feature feature) {
        this.movie = movie;
        this.screen = screen;
        this.startTime = startTime;
        this.endTime = endTime;
        this.feature = feature;
    }

    /** Creates the show, one AVAILABLE ShowSeat per seat of its screen, and adds it to the screen. */
    public static Show schedule(Movie movie, Screen screen, LocalDateTime startTime, LocalDateTime endTime, Feature feature) {
        Show show = new Show(movie, screen, startTime, endTime, feature);
        for (Seat seat : screen.getSeats()) {
            show.showSeats.add(new ShowSeat(show, seat, ShowSeatStatus.AVAILABLE));
        }
        screen.addShow(show);
        return show;
    }

    public ShowSeatType addShowSeatType(SeatType seatType, int price) {
        ShowSeatType showSeatType = new ShowSeatType(this, seatType, price);
        showSeatTypes.add(showSeatType);
        return showSeatType;
    }

    public Optional<ShowSeat> findShowSeat(String seatNumber) {
        return showSeats.stream()
                .filter(showSeat -> showSeat.getSeat().getSeatNumber().equals(seatNumber))
                .findFirst();
    }

    /** R10: the price of a seat is a function of the show and the seat type. */
    public int priceOf(SeatType seatType) {
        return showSeatTypes.stream()
                .filter(showSeatType -> showSeatType.getSeatType() == seatType)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No price for " + seatType + " in this show"))
                .getPrice();
    }

    public boolean overlaps(LocalDateTime otherStart, LocalDateTime otherEnd) {
        return startTime.isBefore(otherEnd) && otherStart.isBefore(endTime);
    }

    public Movie getMovie() {
        return movie;
    }

    public Screen getScreen() {
        return screen;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Feature getFeature() {
        return feature;
    }

    public ShowStatus getStatus() {
        return status;
    }

    public void setStatus(ShowStatus status) {
        this.status = status;
        touch();
    }

    public List<ShowSeat> getShowSeats() {
        return Collections.unmodifiableList(showSeats);
    }

    public List<ShowSeatType> getShowSeatTypes() {
        return Collections.unmodifiableList(showSeatTypes);
    }
}
