package com.scaler.LLD.Module_3.Class_4.model;

import java.util.Objects;

/** What a player marks cells with. Two symbols are the same if they use the same character. */
public class Symbol {
    private final char character;
    private final String name;

    public Symbol(char character, String name) {
        this.character = character;
        this.name = name;
    }

    public char getCharacter() {
        return character;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Symbol other && character == other.character;
    }

    @Override
    public int hashCode() {
        return Objects.hash(character);
    }

    @Override
    public String toString() {
        return String.valueOf(character);
    }
}
