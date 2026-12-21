package com.scaler.LLD.Module_3.Class_8;

import com.scaler.LLD.Module_3.Class_8.model.Payment;
import com.scaler.LLD.Module_3.Class_8.model.Screen;
import com.scaler.LLD.Module_3.Class_8.model.Show;
import com.scaler.LLD.Module_3.Class_8.model.ShowSeat;
import com.scaler.LLD.Module_3.Class_8.model.Theatre;
import com.scaler.LLD.Module_3.Class_8.model.Ticket;
import com.scaler.LLD.Module_3.Class_8.model.User;
import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;
import com.scaler.LLD.Module_3.Class_8.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_8.model.enums.SeatType;
import com.scaler.LLD.Module_3.Class_8.service.PaymentService;
import com.scaler.LLD.Module_3.Class_8.service.TicketService;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * The user journey from class, on the design: city -> theatre -> show of a movie -> seats -> ticket ->
 * payment. Then every requirement the system enforces, by trying to break it.
 */
public class Client {
    public static void main(String[] args) {
        SampleData data = new SampleData();
        TicketService ticketService = new TicketService();
        PaymentService paymentService = new PaymentService();
        User rehber = new User("Rehber", "rehber@example.com");
        User abhishek = new User("Abhishek", "abhishek@example.com");

        System.out.println("=== 1. Pick a city: " + data.bengaluru.getName() + " ===");
        System.out.println("  theatres: " + data.bengaluru.getTheatres().stream().map(Theatre::getName).collect(Collectors.joining(", ")));

        System.out.println("\n=== 2. Shows of '" + data.avengers.getName() + "' (you book a show, not a movie) ===");
        for (Theatre theatre : data.bengaluru.getTheatres()) {
            for (Screen screen : theatre.getScreens()) {
                for (Show show : screen.getShows()) {
                    System.out.printf("  show %d: %s / %s / %s-%s / %s%n", show.getId(), theatre.getName(), screen.getName(),
                            show.getStartTime().toLocalTime(), show.getEndTime().toLocalTime(), show.getFeature());
                }
            }
        }

        Show show = data.sixPm;
        System.out.println("\n=== 3. Seat map of show " + show.getId() + " (GOLD Rs " + show.priceOf(SeatType.GOLD)
                + ", SILVER Rs " + show.priceOf(SeatType.SILVER) + ") ===");
        printSeatMap(show);

        System.out.println("\n=== 4. Rehber books A1, A2 and C3 (2 GOLD + 1 SILVER) ===");
        Ticket ticket = ticketService.bookTicket(rehber, show, List.of("A1", "A2", "C3"));
        System.out.println("  ticket " + ticket.getId() + ": " + ticket.getStatus() + ", Rs " + ticket.getAmount()
                + " (300 + 300 + 200); seats " + statuses(ticket));

        System.out.println("\n=== 5. Pay in parts, online only ===");
        for (Object[] part : new Object[][]{{500, PaymentMode.UPI}, {300, PaymentMode.CARD}}) {
            Payment payment = paymentService.pay(ticket, (Integer) part[0], (PaymentMode) part[1]);
            System.out.println("  Rs " + payment.getAmount() + " by " + payment.getMode() + " (" + payment.getReferenceNumber()
                    + ") -> due Rs " + ticket.amountDue() + ", ticket " + ticket.getStatus());
        }
        System.out.println("  seats " + statuses(ticket));
        printSeatMap(show);

        System.out.println("\n=== 6. What the system refuses ===");
        attempt("11 seats in one booking (R7)", () -> ticketService.bookTicket(abhishek, show,
                List.of("B1", "B2", "B3", "B4", "B5", "C1", "C2", "C4", "C5", "D1", "D2")));
        attempt("A1 again for the same show (R8)", () -> ticketService.bookTicket(abhishek, show, List.of("A1")));
        attempt("the same seat twice in one booking", () -> ticketService.bookTicket(abhishek, show, List.of("B1", "B1")));
        attempt("a seat the screen doesn't have", () -> ticketService.bookTicket(abhishek, show, List.of("Z9")));
        Ticket other = ticketService.bookTicket(abhishek, show, List.of("D5"));
        attempt("paying Rs 500 on a Rs 200 ticket", () -> paymentService.pay(other, 500, PaymentMode.UPI));
        attempt("paying again once CONFIRMED", () -> paymentService.pay(ticket, 100, PaymentMode.UPI));
        attempt("a show overlapping 18:00-20:30 on Screen 3 (R4)", () -> data.showService.createShow(
                data.galaxyRun, data.screen3, SampleData.at(20, 0), Feature.TWO_D, Map.of(SeatType.GOLD, 250, SeatType.SILVER, 150)));
        attempt("IMAX on a screen without IMAX (R14)", () -> data.showService.createShow(
                data.avengers, data.screen3, SampleData.at(9, 0), Feature.IMAX, Map.of(SeatType.GOLD, 250, SeatType.SILVER, 150)));
        attempt("a show with no SILVER price (R10)", () -> data.showService.createShow(
                data.galaxyRun, data.screen3, SampleData.at(9, 0), Feature.TWO_D, Map.of(SeatType.GOLD, 250)));

        System.out.println("\n=== 7. The 9 PM show is untouched: A1 is " + data.ninePm.findShowSeat("A1").orElseThrow().getStatus()
                + " there ===");
    }

    private static String statuses(Ticket ticket) {
        return ticket.getShowSeats().stream()
                .map(showSeat -> showSeat.getSeat().getSeatNumber() + "=" + showSeat.getStatus())
                .collect(Collectors.joining(", "));
    }

    private static void printSeatMap(Show show) {
        StringBuilder row = new StringBuilder();
        int currentRow = -1;
        for (ShowSeat showSeat : show.getShowSeats()) {
            if (showSeat.getSeat().getRow() != currentRow) {
                if (row.length() > 0) {
                    System.out.println(row);
                }
                currentRow = showSeat.getSeat().getRow();
                row = new StringBuilder(String.format("  %-7s", showSeat.getSeat().getSeatType()));
            }
            String mark = switch (showSeat.getStatus()) {
                case AVAILABLE -> "  ";
                case BLOCKED -> "~~";
                case BOOKED -> "XX";
            };
            row.append("[").append(showSeat.getSeat().getSeatNumber()).append(mark).append("] ");
        }
        System.out.println(row + "\n  (~~ blocked while paying, XX booked)");
    }

    private static void attempt(String label, Supplier<?> action) {
        try {
            action.get();
            System.out.println("  " + label + " -> accepted (unexpected)");
        } catch (RuntimeException e) {
            System.out.printf("  %-48s -> %s: %s%n", label, e.getClass().getSimpleName(), e.getMessage());
        }
    }
}
