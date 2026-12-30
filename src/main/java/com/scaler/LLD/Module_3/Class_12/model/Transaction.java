package com.scaler.LLD.Module_3.Class_12.model;

/** One settle-up step: from pays to the amount. */
public record Transaction(User from, User to, int amount) {
    @Override
    public String toString() {
        return from + " pays " + to + " Rs " + amount;
    }
}
