package com.scaler.Splitwise.model.command;

import com.scaler.Splitwise.model.User;
import com.scaler.Splitwise.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Input: register Asha 9810000001 secret1 (name, phone, password). */
@Component
@RequiredArgsConstructor
public class RegisterCommand implements BaseCommand {
    private final UserService userService;

    @Override
    public boolean matches(String command) {
        return command.split(" ")[0]
                .equalsIgnoreCase("register");
    }

    @Override
    public void execute(String command) {
        String[] tokens = command.split(" ");
        if (tokens.length != 4) {
            throw new IllegalArgumentException(
                    "usage: register <name> <phone number> <password>");
        }
        User user = userService.register(tokens[1], tokens[2], tokens[3]);
        System.out.println("  registered " + user.getName()
                + " as u" + user.getId());
    }
}
