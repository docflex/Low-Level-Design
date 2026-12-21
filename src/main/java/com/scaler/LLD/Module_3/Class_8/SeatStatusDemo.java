package com.scaler.LLD.Module_3.Class_8;

import com.scaler.LLD.Module_3.Class_8.model.Show;
import com.scaler.LLD.Module_3.Class_8.model.ShowSeat;
import com.scaler.LLD.Module_3.Class_8.model.Ticket;
import com.scaler.LLD.Module_3.Class_8.model.User;
import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_8.service.PaymentService;
import com.scaler.LLD.Module_3.Class_8.service.TicketService;

import java.util.List;

/**
 * Why seat status can't live on Seat. Seat A1 has two shows today, 6 PM and 9 PM. With the status on
 * the seat, booking A1 for 6 PM blocks it for 9 PM too. With a ShowSeat row per (show, seat), the two
 * bookings are independent (Quiz 1 and Quiz 2).
 */
public class SeatStatusDemo {

    /** The first model from class: status (and price) stored on the seat itself. */
    static final class SeatWithStatus {
        final String seatNumber;
        String status = "FREE";

        SeatWithStatus(String seatNumber) {
            this.seatNumber = seatNumber;
        }

        String book(String forShow) {
            if (!status.equals("FREE")) {
                return "REFUSED -- A1 is " + status + " (it doesn't know which show that was for)";
            }
            status = "OCCUPIED";
            return "OK, A1 = OCCUPIED";
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Status on Seat: A1 | GOLD | FREE | 1 | 1 | 500 ===");
        SeatWithStatus a1 = new SeatWithStatus("A1");
        System.out.println("  Rehber books A1 for 6 PM   -> " + a1.book("6 PM"));
        System.out.println("  Abhishek books A1 for 9 PM -> " + a1.book("9 PM"));

        System.out.println("\n=== 2. Status on ShowSeat: one row per (show, seat) ===");
        SampleData data = new SampleData();
        TicketService tickets = new TicketService();
        Ticket sixPm = tickets.bookTicket(new User("Rehber", "rehber@example.com"), data.sixPm, List.of("A1"));
        new PaymentService().pay(sixPm, sixPm.getAmount(), PaymentMode.UPI);
        System.out.println("  Rehber books A1 for 6 PM   -> ticket " + sixPm.getId() + " " + sixPm.getStatus());
        Ticket ninePm = tickets.bookTicket(new User("Abhishek", "abhishek@example.com"), data.ninePm, List.of("A1"));
        System.out.println("  Abhishek books A1 for 9 PM -> ticket " + ninePm.getId() + " " + ninePm.getStatus()
                + " (seat " + ninePm.getShowSeats().get(0).getStatus() + " while he pays)");

        System.out.println("\n=== 3. Quiz 2: the ShowSeat rows for seat A1 on Screen 3 ===");
        System.out.println("  show_id | show  | seat | status");
        int rows = 0;
        for (Show show : data.screen3.getShows()) {
            for (ShowSeat showSeat : show.getShowSeats()) {
                if (showSeat.getSeat().getSeatNumber().equals("A1")) {
                    System.out.printf("  %7d | %s | %-4s | %s%n", show.getId(), show.getStartTime().toLocalTime(),
                            showSeat.getSeat().getSeatNumber(), showSeat.getStatus());
                    rows++;
                }
            }
        }
        System.out.println("  -> " + rows + " rows for one physical seat. They were created with the shows, one per seat"
                + " (" + data.sixPm.getShowSeats().size() + " per show), not by the bookings.");
    }
}
