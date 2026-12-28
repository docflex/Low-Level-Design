package com.scaler.BookMyShow.controller;

import com.scaler.BookMyShow.dto.request.BookTicketRequestDTO;
import com.scaler.BookMyShow.dto.response.BookTicketResponseDTO;
import com.scaler.BookMyShow.model.Ticket;
import com.scaler.BookMyShow.model.enums.BookingResponseStatus;
import com.scaler.BookMyShow.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    public BookTicketResponseDTO bookTicket(BookTicketRequestDTO request) {
        BookTicketResponseDTO response = new BookTicketResponseDTO();

        try {
            Ticket ticket = ticketService.bookTicket(
                    request.getUserId(),
                    request.getShowId(),
                    request.getSeatIds()
            );

            response.setBookingId(ticket.getNumber());
            response.setAmount(ticket.getAmount());
            response.setStatus(BookingResponseStatus.SUCCESS);


        } catch (Exception e) {
            response.setStatus(BookingResponseStatus.FAILED);
        }

        return response;
    }
}
