package com.scaler.BookMyShow.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookTicketRequestDTO {
    private int userId;
    private int showId;
    private List<Integer> seatIds;
}
