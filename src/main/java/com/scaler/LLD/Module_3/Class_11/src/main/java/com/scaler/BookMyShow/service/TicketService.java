package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.model.Show;
import com.scaler.BookMyShow.model.ShowSeat;
import com.scaler.BookMyShow.model.Ticket;
import com.scaler.BookMyShow.model.User;
import com.scaler.BookMyShow.model.enums.SeatStatus;
import com.scaler.BookMyShow.model.enums.TicketStatus;
import com.scaler.BookMyShow.repository.ShowRepository;
import com.scaler.BookMyShow.repository.ShowSeatRepository;
import com.scaler.BookMyShow.repository.TicketRepository;
import com.scaler.BookMyShow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final UserRepository userRepository;
    private final ShowRepository showRepository;
    private final PriceCalculator priceCalculator;
    private final TicketRepository ticketRepository;
    private final ShowSeatRepository showSeatRepository;

    private static final int MAX_SEAT_COUNT = 10;
    public static final int MAX_SEAT_BLOCKED_DURATION_MINS = 15;

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Ticket bookTicket(int userId, int showId, List<Integer> seatIds) {
        if (seatIds.size() > MAX_SEAT_COUNT || seatIds.isEmpty()) {
            throw new RuntimeException("Invalid Seat Count: " + seatIds.size());
        }
        if (seatIds.stream().distinct().count() != seatIds.size()) {
            throw new RuntimeException("Duplicate seats in the request");
        }

        User bookedBy = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(
                        "No User Exists with Id: " + userId));
        Show bookedShow = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException(
                        "No Show Exists with Id: " + showId));

        // findAllById silently skips ids it can't find: all or none
        List<ShowSeat> bookedShowSeats =
                showSeatRepository.findAllById(seatIds);
        if (bookedShowSeats.size() != seatIds.size()) {
            throw new RuntimeException("Some seats don't exist");
        }

        // LocalDateTime, like blockedAt: Duration.between needs two of a kind
        LocalDateTime now = LocalDateTime.now();

        for (ShowSeat showSeat : bookedShowSeats) {
            if (showSeat.getShow().getId() != showId) {
                throw new RuntimeException("Seat " + showSeat.getId()
                        + " doesn't belong to show " + showId);
            }

            boolean isAvailable = showSeat.getStatus() == SeatStatus.EMPTY;

            boolean isExpired = showSeat.getStatus() == SeatStatus.BLOCKED
                    && Duration.between(showSeat.getBlockedAt(), now)
                    .toMinutes() >= MAX_SEAT_BLOCKED_DURATION_MINS;

            if (!(isAvailable || isExpired)) {
                throw new RuntimeException("Cannot Fulfill all Seats");
            }
        }

        // Soft Block the Seats
        List<ShowSeat> savedShowSeats = bookedShowSeats.stream()
                .map((showSeat) -> {
                    showSeat.setStatus(SeatStatus.BLOCKED);
                    showSeat.setBlockedAt(now);
                    return showSeatRepository.save(showSeat);
                }).toList();

        // Create the Ticket
        int bookingAmount =
                priceCalculator.calculatePrice(savedShowSeats, bookedShow);

        Ticket ticket = Ticket.builder()
                .number(UUID.randomUUID().toString())
                .status(TicketStatus.PAYMENT_PENDING)
                .amount(bookingAmount)
                .user(bookedBy)
                .seats(savedShowSeats)
                .show(bookedShow)
                .build();

        return ticketRepository.save(ticket);
    }
}
