package com.scaler.BookMyShow.repository;

import com.scaler.BookMyShow.model.Show;
import com.scaler.BookMyShow.model.ShowSeatType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatTypeRepository
        extends JpaRepository<ShowSeatType, Integer> {
    /** Derived query: Spring Data builds "where show_id = ?" from the name. */
    List<ShowSeatType> findAllByShow(Show show);
}
