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

@Service
@RequiredArgsConstructor
public class PriceCalculator {
    private final ShowSeatTypeRepository showSeatTypeRepository;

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
