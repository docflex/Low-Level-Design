package com.scaler.BookMyShow.repository;

import com.scaler.BookMyShow.model.Ticket;
import com.scaler.BookMyShow.model.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    /** Tickets still waiting for payment after their seats' block ran out. */
    @Modifying
    @Query("update Ticket t set t.status = :cancelled"
            + " where t.status = :pending and t.createdAt < :cutoff")
    int cancelPendingBefore(LocalDateTime cutoff, TicketStatus pending,
                            TicketStatus cancelled);
}
