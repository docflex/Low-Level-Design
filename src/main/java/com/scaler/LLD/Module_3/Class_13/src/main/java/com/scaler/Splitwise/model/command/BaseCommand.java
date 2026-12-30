package com.scaler.Splitwise.model.command;

/** A command of the command line: it recognises its own input and runs it. */
public interface BaseCommand {
    boolean matches(String input);

    void execute(String input);
}
