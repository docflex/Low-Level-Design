package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.model.enums.Feature;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Table "shows": SHOW is a reserved word in MySQL, so a table called show can't be created as-is. */
@Getter
@Setter
@Entity
@Table(name = "shows")
public class Show extends BaseEntity {
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "show_features", joinColumns = @JoinColumn(name = "show_id"))
    @Column(name = "feature")
    private List<Feature> features = new ArrayList<>();
}
