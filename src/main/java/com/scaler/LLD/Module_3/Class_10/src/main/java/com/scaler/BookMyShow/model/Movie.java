package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.model.enums.Feature;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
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

    private String description;
}
