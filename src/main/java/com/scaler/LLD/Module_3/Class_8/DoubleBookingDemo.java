package com.scaler.LLD.Module_3.Class_8;

import com.scaler.LLD.Module_3.Class_8.model.Ticket;
import com.scaler.LLD.Module_3.Class_8.model.User;
import com.scaler.LLD.Module_3.Class_8.service.TicketService;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * R8 -- no two users can book the same seat for the same show -- under real concurrency. Two users
 * press "Book A1" at the same moment, 200 times over, each time on a fresh show. TicketService checks
 * and blocks the seats under the show's lock, so exactly one of the two wins every time.
 */
public class DoubleBookingDemo {
    public static void main(String[] args) throws Exception {
        TicketService tickets = new TicketService();
        User rehber = new User("Rehber", "rehber@example.com");
        User abhishek = new User("Abhishek", "abhishek@example.com");
        ExecutorService pool = Executors.newFixedThreadPool(2);
        int oneWinner = 0;
        int rounds = 200;
        try {
            for (int round = 0; round < rounds; round++) {
                SampleData data = new SampleData();
                CyclicBarrier together = new CyclicBarrier(2);
                Callable<Boolean> r = () -> attempt(tickets, rehber, data, together);
                Callable<Boolean> a = () -> attempt(tickets, abhishek, data, together);
                Future<Boolean> first = pool.submit(r);
                Future<Boolean> second = pool.submit(a);
                int winners = (first.get() ? 1 : 0) + (second.get() ? 1 : 0);
                if (winners == 1) {
                    oneWinner++;
                }
            }
        } finally {
            pool.shutdown();
        }
        System.out.println("=== Two users, seat A1, same show, same moment ===");
        System.out.println("  rounds: " + rounds + ", rounds with exactly one ticket: " + oneWinner
                + (oneWinner == rounds ? " -- the seat was never sold twice" : " -- DOUBLE BOOKING"));
    }

    private static boolean attempt(TicketService tickets, User user, SampleData data, CyclicBarrier together) throws Exception {
        together.await();
        try {
            Ticket ticket = tickets.bookTicket(user, data.sixPm, List.of("A1"));
            return ticket != null;
        } catch (IllegalStateException alreadyTaken) {
            return false;
        }
    }
}
