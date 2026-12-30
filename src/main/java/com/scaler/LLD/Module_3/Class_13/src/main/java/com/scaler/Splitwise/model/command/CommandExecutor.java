package com.scaler.Splitwise.model.command;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Hands each input line to the first command that matches it. Spring
 * injects every BaseCommand bean into the list, so a new command is just a
 * new @Component class -- nothing here changes.
 */
@Component
@RequiredArgsConstructor
public class CommandExecutor {
    private final List<BaseCommand> supportedCommands;

    public void executeCommand(String input) {
        System.out.println("> " + input);
        for (BaseCommand command : supportedCommands) {
            if (command.matches(input)) {
                try {
                    command.execute(input);
                } catch (IllegalArgumentException e) {
                    System.out.println("  refused: " + e.getMessage());
                }
                return;
            }
        }
        System.out.println("  unknown command");
    }

    public List<String> supportedCommandNames() {
        return supportedCommands.stream()
                .map(c -> c.getClass().getSimpleName())
                .sorted()
                .toList();
    }
}
