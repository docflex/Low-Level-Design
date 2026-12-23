package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.model.enums.Feature;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * A List of values (not of entities) needs @ElementCollection: each list gets its own small table,
 * one row per value. Without it, Hibernate squeezes the whole list into one binary column.
 */
@Getter
@Setter
@Entity
@Table(name = "movies")
public class Movie extends BaseEntity {
    private String title;

    @ElementCollection
    @CollectionTable(name = "movie_cast", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "person")
    private List<String> cast = new ArrayList<>();

    private String genre;

    @ElementCollection
    @CollectionTable(name = "movie_languages", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "language")
    private List<String> languages = new ArrayList<>();

    @ElementCollection
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "movie_features", joinColumns = @JoinColumn(name = "movie_id"))
    @Column(name = "feature")
    private List<Feature> features = new ArrayList<>();

    @Column(length = 2000)
    private String description;
}
