package com.scaler.LLD.Module_3.Class_8.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** R2: a city has many theatres. City <-> Theatre is bidirectional because both ways are queried. */
public class City extends BaseEntity {
    private final String name;
    private final List<Theatre> theatres = new ArrayList<>();

    public City(String name) {
        this.name = name;
    }

    /** The only way to create a theatre, so the theatre's city and the city's list always agree. */
    public Theatre addTheatre(String theatreName) {
        Theatre theatre = new Theatre(theatreName, this);
        theatres.add(theatre);
        return theatre;
    }

    public String getName() {
        return name;
    }

    public List<Theatre> getTheatres() {
        return Collections.unmodifiableList(theatres);
    }
}
