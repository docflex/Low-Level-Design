package com.scaler.LLD.Module_3.Class_2.tictactoe.models;

import java.util.Objects;

/** What a player marks cells with. Two symbols are the same if they look the same (same image). */
public class Symbol {
    private final String image;
    private final String name;

    public Symbol(String image, String name) {
        this.image = image;
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Symbol other && image.equals(other.image);
    }

    @Override
    public int hashCode() {
        return Objects.hash(image);
    }

    @Override
    public String toString() {
        return image;
    }
}
