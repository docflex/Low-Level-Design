package com.scaler.Splitwise.model.command;

public interface BaseCommand {
    boolean matches(String command);
    void execute(String command);
}
