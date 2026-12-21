package com.scaler.LLD.Module_3.Class_8.service;

import com.scaler.LLD.Module_3.Class_8.model.Show;
import com.scaler.LLD.Module_3.Class_8.model.ShowSeat;
import com.scaler.LLD.Module_3.Class_8.model.Ticket;
import com.scaler.LLD.Module_3.Class_8.model.User;
import com.scaler.LLD.Module_3.Class_8.model.enums.ShowSeatStatus;
import com.scaler.LLD.Module_3.Class_8.model.enums.ShowStatus;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Booking: a user picks up to 10 seats (R7) of one show (R5). The seats are BLOCKED while the ticket
 * is being paid for, and become BOOKED once it is fully paid (PaymentService).
 */
public class TicketService {
    public static final int MAX_SEATS_PER_BOOKING = 10;

    public Ticket bookTicket(User user, Show show, List<String> seatNumbers) {
        if (show.getStatus() != ShowStatus.SCHEDULED) {
            throw new IllegalStateException("The show is " + show.getStatus());
        }
        if (seatNumbers.isEmpty() || seatNumbers.size() > MAX_SEATS_PER_BOOKING) {
            throw new IllegalArgumentException("Pick 1 to " + MAX_SEATS_PER_BOOKING + " seats, not " + seatNumbers.size());
        }
        if (new HashSet<>(seatNumbers).size() != seatNumbers.size()) {
            throw new IllegalArgumentException("The same seat is listed twice: " + seatNumbers);
        }
        List<ShowSeat> showSeats = new ArrayList<>();
        for (String seatNumber : seatNumbers) {
            showSeats.add(show.findShowSeat(seatNumber)
                    .orElseThrow(() -> new IllegalArgumentException("No seat " + seatNumber + " on " + show.getScreen().getName())));
        }

        // R8: check AND block the seats as one step, under the show's lock -- two users can't both pass the check
        synchronized (show) {
            for (ShowSeat showSeat : showSeats) {
                if (showSeat.getStatus() != ShowSeatStatus.AVAILABLE) {
                    throw new IllegalStateException("Seat " + showSeat.getSeat().getSeatNumber() + " is already "
                            + showSeat.getStatus() + " for this show");
                }
            }
            showSeats.forEach(showSeat -> showSeat.setStatus(ShowSeatStatus.BLOCKED));
        }

        int amount = showSeats.stream().mapToInt(showSeat -> show.priceOf(showSeat.getSeat().getSeatType())).sum();
        return new Ticket(user, show, showSeats, amount);
    }
}
