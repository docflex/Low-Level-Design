package com.scaler.BookMyShow.service;

import com.scaler.BookMyShow.model.enums.SeatStatus;
import com.scaler.BookMyShow.model.enums.TicketStatus;
import com.scaler.BookMyShow.repository.ShowSeatRepository;
import com.scaler.BookMyShow.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * Background clean-up: every minute, seats blocked for longer than the
 * payment window go back to EMPTY, and their unpaid tickets are cancelled.
 * bookTicket already treats an expired block as free, so this job keeps the
 * seat map and the tickets honest; correctness doesn't depend on it.
 * Runs only with bookmyshow.jobs.enabled=true (see SchedulingConfig).
 * With several instances, each runs it -- fine for
 * these idempotent UPDATEs; a one-runner job needs a lock (e.g. ShedLock).
 */
@Component
@RequiredArgsConstructor
public class SeatReleaseJob {
    private final ShowSeatRepository showSeatRepository;
    private final TicketRepository ticketRepository;

    @Scheduled(fixedRate = 60_000)
    @Transactional
    public int releaseExpiredBlocks() {
        LocalDateTime cutoff = LocalDateTime.now()
                .minusMinutes(TicketService.MAX_SEAT_BLOCKED_DURATION_MINS);
        ticketRepository.cancelPendingBefore(cutoff,
                TicketStatus.PAYMENT_PENDING, TicketStatus.CANCELLED);
        return showSeatRepository.releaseBlockedBefore(cutoff,
                SeatStatus.BLOCKED, SeatStatus.EMPTY);
    }
}
