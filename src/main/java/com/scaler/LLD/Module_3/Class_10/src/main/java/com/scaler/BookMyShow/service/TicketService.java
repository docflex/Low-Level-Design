package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.model.Show;
import com.scaler.BookMyShow.model.Ticket;
import com.scaler.BookMyShow.model.User;
import com.scaler.BookMyShow.repository.ShowRepository;
import com.scaler.BookMyShow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final UserRepository userRepository;
    private final ShowRepository showRepository;

    public Ticket bookTicket(int userId, int showId, List<Integer> seatIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("No User Exists with Id: " + userId));
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("No Show Exists with Id: " + showId));

        return null;
    }
}
