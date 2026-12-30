package com.scaler.Splitwise.homework;

import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.command.BaseCommand;
import com.scaler.Splitwise.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Input: u1 addExpense g1 Hotel paid u1=8000 owed u1=2000 u2=2000 ...
 * Use - instead of g1 for an expense outside any group.
 */
@Component
@RequiredArgsConstructor
public class AddExpenseCommand implements BaseCommand {
    private final ExpenseService expenseService;

    @Override
    public boolean matches(String command) {
        String[] tokens = command.split(" ");
        return tokens.length > 1 && tokens[1].equalsIgnoreCase("addExpense");
    }

    @Override
    public void execute(String command) {
        String[] tokens = command.split(" ");
        int owedAt = indexOf(tokens, "owed");
        if (tokens.length < 8 || !tokens[4].equals("paid") || owedAt < 0) {
            throw new IllegalArgumentException(
                    "usage: u<id> addExpense g<id>|- <description> "
                            + "paid u<id>=<amount>... owed u<id>=<amount>...");
        }
        Map<Integer, Integer> paid = amounts(tokens, 5, owedAt);
        Map<Integer, Integer> owed = amounts(tokens, owedAt + 1, tokens.length);
        Expense expense = expenseService.addExpense(tokens[3],
                Ids.groupOrNone(tokens[2]), paid, owed);
        System.out.println("  added " + expense.getDescription()
                + " Rs " + expense.getTotalAmount());
    }

    private static Map<Integer, Integer> amounts(String[] tokens,
                                                 int from, int to) {
        Map<Integer, Integer> amounts = new LinkedHashMap<>();
        for (int i = from; i < to; i++) {
            String[] parts = tokens[i].split("=");
            amounts.merge(Ids.user(parts[0]), Integer.parseInt(parts[1]),
                    Integer::sum);
        }
        return amounts;
    }

    private static int indexOf(String[] tokens, String word) {
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].equals(word)) {
                return i;
            }
        }
        return -1;
    }
}
