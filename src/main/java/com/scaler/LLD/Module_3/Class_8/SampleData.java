package com.scaler.LLD.Module_3.Class_8;

import com.scaler.LLD.Module_3.Class_8.model.City;
import com.scaler.LLD.Module_3.Class_8.model.Movie;
import com.scaler.LLD.Module_3.Class_8.model.Screen;
import com.scaler.LLD.Module_3.Class_8.model.Show;
import com.scaler.LLD.Module_3.Class_8.model.Theatre;
import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;
import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;
import com.scaler.LLD.Module_3.Class_8.service.ShowService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

/**
 * One city, two theatres, one screen each (rows A-B GOLD, rows C-D SILVER, 5 seats per row), and
 * three shows. Made-up sample data: names, durations and casts are not real listings.
 */
public final class SampleData {
    public static final LocalDate DAY = LocalDate.of(2026, 12, 24);

    public final ShowService showService = new ShowService();
    public final City bengaluru = new City("Bengaluru");
    public final Theatre pvr = bengaluru.addTheatre("PVR Phoenix");
    public final Theatre inox = bengaluru.addTheatre("INOX Garuda");
    public final Screen screen3 = pvr.addScreen("Screen 3", List.of(Feature.TWO_D, Feature.THREE_D, Feature.DOLBY));
    public final Screen audi1 = inox.addScreen("Audi 1", List.of(Feature.TWO_D, Feature.IMAX));
    public final Movie avengers = new Movie("Avengers: Doomsday", 150, List.of("Actor A", "Actor B"),
            List.of("Action"), List.of("English", "Hindi"), List.of(Feature.TWO_D, Feature.THREE_D, Feature.IMAX));
    public final Movie galaxyRun = new Movie("Galaxy Run", 120, List.of("Actor C"),
            List.of("Sci-Fi"), List.of("English"), List.of(Feature.TWO_D));
    public final Show sixPm;
    public final Show ninePm;
    public final Show inoxImax;

    public SampleData() {
        addSeats(screen3);
        addSeats(audi1);
        Map<SeatType, Integer> pvrPrices = Map.of(SeatType.GOLD, 300, SeatType.SILVER, 200);
        sixPm = showService.createShow(avengers, screen3, at(18, 0), Feature.TWO_D, pvrPrices);
        ninePm = showService.createShow(avengers, screen3, at(21, 0), Feature.TWO_D, pvrPrices);
        inoxImax = showService.createShow(avengers, audi1, at(19, 0), Feature.IMAX,
                Map.of(SeatType.GOLD, 450, SeatType.SILVER, 350));
    }

    public static LocalDateTime at(int hour, int minute) {
        return LocalDateTime.of(DAY, LocalTime.of(hour, minute));
    }

    private static void addSeats(Screen screen) {
        String rows = "ABCD";
        for (int r = 0; r < rows.length(); r++) {
            SeatType type = r < 2 ? SeatType.GOLD : SeatType.SILVER;
            for (int c = 1; c <= 5; c++) {
                screen.addSeat("" + rows.charAt(r) + c, type, r + 1, c);
            }
        }
    }
}
