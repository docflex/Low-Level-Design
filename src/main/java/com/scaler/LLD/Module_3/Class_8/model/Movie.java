package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;

import java.util.List;

/** R13: cast, genres and languages; R14: the features (formats) the movie is released in. */
public class Movie extends BaseEntity {
    private final String name;
    private final int durationInMinutes;
    private final List<String> cast;
    private final List<String> genres;
    private final List<String> languages;
    private final List<Feature> features;

    public Movie(String name, int durationInMinutes, List<String> cast, List<String> genres,
                 List<String> languages, List<Feature> features) {
        this.name = name;
        this.durationInMinutes = durationInMinutes;
        this.cast = List.copyOf(cast);
        this.genres = List.copyOf(genres);
        this.languages = List.copyOf(languages);
        this.features = List.copyOf(features);
    }

    public String getName() {
        return name;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public List<String> getCast() {
        return cast;
    }

    public List<String> getGenres() {
        return genres;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public List<Feature> getFeatures() {
        return features;
    }
}
