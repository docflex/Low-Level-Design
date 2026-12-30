package com.scaler.Splitwise.homework;

import com.scaler.Splitwise.model.command.BaseCommand;
import com.scaler.Splitwise.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Input: u4 pay u1 2600 g1 -- records a settle-up payment that was made. */
@Component
@RequiredArgsConstructor
public class PayCommand implements BaseCommand {
    private final ExpenseService expenseService;

    @Override
    public boolean matches(String command) {
        String[] tokens = command.split(" ");
        return tokens.length > 1 && tokens[1].equalsIgnoreCase("pay");
    }

    @Override
    public void execute(String command) {
        String[] tokens = command.split(" ");
        if (tokens.length != 5) {
            throw new IllegalArgumentException(
                    "usage: u<id> pay u<id> <amount> g<id>|-");
        }
        expenseService.recordPayment(Ids.user(tokens[0]), Ids.user(tokens[2]),
                Integer.parseInt(tokens[3]), Ids.groupOrNone(tokens[4]));
        System.out.println("  recorded: " + tokens[0] + " paid " + tokens[2]
                + " Rs " + tokens[3]);
    }
}
