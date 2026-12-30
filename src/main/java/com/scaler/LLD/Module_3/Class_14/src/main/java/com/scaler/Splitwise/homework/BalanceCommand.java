package com.scaler.Splitwise.homework;

import com.scaler.Splitwise.model.command.BaseCommand;
import com.scaler.Splitwise.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/** Input: u4 balance -- what the user owes or gets back, over everything. */
@Component
@RequiredArgsConstructor
public class BalanceCommand implements BaseCommand {
    private final ExpenseService expenseService;

    @Override
    public boolean matches(String command) {
        String[] tokens = command.split(" ");
        return tokens.length == 2 && tokens[1].equalsIgnoreCase("balance");
    }

    @Override
    public void execute(String command) {
        int balance = expenseService.balance(Ids.user(command.split(" ")[0]));
        System.out.println(balance >= 0 ? "  gets back Rs " + balance
                : "  owes Rs " + -balance);
    }
}
