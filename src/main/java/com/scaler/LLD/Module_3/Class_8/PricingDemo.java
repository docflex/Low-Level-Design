package com.scaler.LLD.Module_3.Class_8;

import com.scaler.LLD.Module_3.Class_8.model.Show;
import com.scaler.LLD.Module_3.Class_8.model.ShowSeat;
import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;
import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * Where the price lives. Price depends on the show and the seat TYPE (R10), not on the individual seat.
 * Storing it on every ShowSeat repeats it once per seat; ShowSeatType stores it once per (show, type).
 */
public class PricingDemo {

    /** The first idea from class: a price column on every (show, seat) row. */
    record PricedShowSeat(Show show, ShowSeat showSeat, int[] price) {
    }

    public static void main(String[] args) {
        SampleData data = new SampleData();
        Show show = data.ninePm;

        System.out.println("=== 1. Price on every ShowSeat row: raise GOLD for the 9 PM show to Rs 500 ===");
        List<PricedShowSeat> rows = new ArrayList<>();
        for (ShowSeat showSeat : show.getShowSeats()) {
            rows.add(new PricedShowSeat(show, showSeat, new int[]{show.priceOf(showSeat.getSeat().getSeatType())}));
        }
        int changed = 0;
        for (PricedShowSeat row : rows) {
            if (row.showSeat().getSeat().getSeatType() == SeatType.GOLD) {   // needs the seat's type: a join with Seat
                row.price()[0] = 500;
                changed++;
            }
        }
        System.out.println("  rows changed: " + changed + " (one per GOLD seat; a 300-seat hall could have 100+)");

        System.out.println("\n=== 2. The same update, interrupted halfway ===");
        int done = 0;
        for (PricedShowSeat row : rows) {
            if (row.showSeat().getSeat().getSeatType() == SeatType.GOLD) {
                row.price()[0] = 650;
                if (++done == 4) {
                    break;
                }
            }
        }
        TreeSet<Integer> goldPrices = new TreeSet<>();
        rows.stream().filter(r -> r.showSeat().getSeat().getSeatType() == SeatType.GOLD).forEach(r -> goldPrices.add(r.price()[0]));
        System.out.println("  GOLD prices in ONE show now: " + goldPrices + " -- two GOLD seats, two different prices");

        System.out.println("\n=== 3. Price on ShowSeatType: one row per (show, seat type) ===");
        System.out.println("  rows for the 9 PM show: " + show.getShowSeatTypes().size() + " (GOLD, SILVER)");
        data.showService.updatePrice(show, SeatType.GOLD, 500);
        System.out.println("  raise GOLD to Rs 500 -> rows changed: 1; every GOLD seat now costs Rs " + show.priceOf(SeatType.GOLD));

        System.out.println("\n=== 4. Quiz 3: matinee GOLD Rs 200, night GOLD Rs 350 -- same screen, same seat type ===");
        Show matinee = data.showService.createShow(data.galaxyRun, data.screen3, SampleData.at(12, 0), Feature.TWO_D,
                Map.of(SeatType.GOLD, 200, SeatType.SILVER, 120));
        data.showService.updatePrice(show, SeatType.GOLD, 350);
        for (Show s : List.of(matinee, show)) {
            System.out.printf("  show %d (%s on %s): GOLD Rs %d%n", s.getId(), s.getStartTime().toLocalTime(),
                    s.getScreen().getName(), s.priceOf(SeatType.GOLD));
        }
        System.out.println("  -> no change to the design: each show has its own ShowSeatType row for GOLD");
    }
}
