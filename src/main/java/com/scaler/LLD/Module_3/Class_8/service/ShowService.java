package com.scaler.LLD.Module_3.Class_8.service;

import com.scaler.LLD.Module_3.Class_8.model.Movie;
import com.scaler.LLD.Module_3.Class_8.model.Screen;
import com.scaler.LLD.Module_3.Class_8.model.Show;
import com.scaler.LLD.Module_3.Class_8.model.ShowSeatType;
import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;
import com.scaler.LLD.Module_3.Class_8.model.enums.ScreenStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;
import com.scaler.LLD.Module_3.Class_8.model.enums.ShowStatus;

import java.time.LocalDateTime;
import java.util.Map;

/** Scheduling shows: one movie per screen at a time (R4), in a format both can play (R14), priced per seat type (R10). */
public class ShowService {

    public Show createShow(Movie movie, Screen screen, LocalDateTime startTime, Feature feature,
                           Map<SeatType, Integer> prices) {
        if (screen.getStatus() != ScreenStatus.OPERATIONAL) {
            throw new IllegalStateException(screen.getName() + " is " + screen.getStatus());
        }
        if (!screen.getFeatures().contains(feature)) {
            throw new IllegalArgumentException(screen.getName() + " can't play " + feature);
        }
        if (!movie.getFeatures().contains(feature)) {
            throw new IllegalArgumentException(movie.getName() + " isn't released in " + feature);
        }
        LocalDateTime endTime = startTime.plusMinutes(movie.getDurationInMinutes());
        for (Show other : screen.getShows()) {
            if (other.getStatus() == ShowStatus.SCHEDULED && other.overlaps(startTime, endTime)) {
                throw new IllegalStateException(screen.getName() + " already runs " + other.getMovie().getName()
                        + " from " + other.getStartTime().toLocalTime() + " to " + other.getEndTime().toLocalTime());
            }
        }
        for (SeatType seatType : screen.getSeatTypes()) {
            Integer price = prices.get(seatType);
            if (price == null || price <= 0) {
                throw new IllegalArgumentException("Every seat type on the screen needs a price; missing " + seatType);
            }
        }
        Show show = Show.schedule(movie, screen, startTime, endTime, feature);
        for (SeatType seatType : screen.getSeatTypes()) {
            show.addShowSeatType(seatType, prices.get(seatType));
        }
        return show;
    }

    /** Changing a price touches exactly one ShowSeatType row, however many seats have that type. */
    public void updatePrice(Show show, SeatType seatType, int newPrice) {
        if (newPrice <= 0) {
            throw new IllegalArgumentException("Price must be more than Rs 0");
        }
        ShowSeatType row = show.getShowSeatTypes().stream()
                .filter(showSeatType -> showSeatType.getSeatType() == seatType)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("This show has no " + seatType + " seats"));
        row.setPrice(newPrice);
    }
}
