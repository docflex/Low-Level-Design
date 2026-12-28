package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.model.SeatType;
import com.scaler.BookMyShow.model.Show;
import com.scaler.BookMyShow.model.ShowSeat;
import com.scaler.BookMyShow.model.ShowSeatType;
import com.scaler.BookMyShow.repository.ShowSeatTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A seat's price depends on the show AND the seat type: one ShowSeatType
 * row per pair. A matinee and a night show, or a weekday and a weekend
 * show, are different Show rows, so each has its own GOLD price already.
 */
@Service
@RequiredArgsConstructor
public class PriceCalculator {
    private final ShowSeatTypeRepository showSeatTypeRepository;

    /** Total in whole rupees for the chosen seats of one show. */
    public int calculatePrice(List<ShowSeat> showSeats, Show show) {
        Map<Integer, Integer> priceBySeatType = new HashMap<>();
        for (ShowSeatType sst : showSeatTypeRepository.findAllByShow(show)) {
            priceBySeatType.put(sst.getType().getId(), sst.getPrice());
        }

        int amount = 0;
        for (ShowSeat showSeat : showSeats) {
            SeatType type = showSeat.getSeat().getType();
            Integer price = priceBySeatType.get(type.getId());
            if (price == null) {
                throw new IllegalStateException("No price for "
                        + type.getName() + " in show " + show.getId());
            }
            amount += price;
        }
        return amount;
    }
}
