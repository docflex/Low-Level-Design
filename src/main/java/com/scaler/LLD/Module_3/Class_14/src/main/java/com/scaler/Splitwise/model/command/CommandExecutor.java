package com.scaler.Splitwise.model.command;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Spring builds this bean once, and passes every bean that implements
 * BaseCommand into the constructor as the list -- including commands added
 * later, without any change here.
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
                } catch (IllegalArgumentException | IllegalStateException e) {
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
