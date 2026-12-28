package com.scaler.BookMyShow.dto.response;

import com.scaler.BookMyShow.model.enums.BookingResponseStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookTicketResponseDTO {
    private String bookingId;
    private int amount;
    private BookingResponseStatus status;
}
