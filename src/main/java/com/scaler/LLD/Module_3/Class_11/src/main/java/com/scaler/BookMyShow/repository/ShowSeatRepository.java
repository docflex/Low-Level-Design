package com.scaler.BookMyShow.repository;

import com.scaler.BookMyShow.model.ShowSeat;
import com.scaler.BookMyShow.model.enums.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat, Integer> {
    /** One UPDATE for every block that started before the cutoff. */
    @Modifying
    @Query("update ShowSeat s set s.status = :empty, s.blockedAt = null"
            + " where s.status = :blocked and s.blockedAt < :cutoff")
    int releaseBlockedBefore(LocalDateTime cutoff, SeatStatus blocked,
                             SeatStatus empty);
}
