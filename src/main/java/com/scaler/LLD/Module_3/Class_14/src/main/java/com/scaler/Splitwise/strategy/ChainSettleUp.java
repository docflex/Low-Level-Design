package com.scaler.Splitwise.strategy;

import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Homework: the brute-force chain. Sort the balances, most negative first;
 * each person pays the next one everything they've collected so far. At
 * most N - 1 payments, but money passes through people owed only a little.
 */
@Component
public class ChainSettleUp implements SettleUpStrategy {
    @Override
    public List<Expense> settleUp(List<Expense> expenses) {
        List<Map.Entry<User, Integer>> line =
                Settlements.netBalances(expenses).entrySet().stream()
                        .filter(e -> e.getValue() != 0)
                        .sorted(Map.Entry.<User, Integer>comparingByValue()
                                .thenComparing(e -> e.getKey().getId()))
                        .toList();

        List<Expense> settlements = new ArrayList<>();
        int carry = 0;   // what person i must pass on: never positive
        for (int i = 0; i < line.size() - 1; i++) {
            carry += line.get(i).getValue();
            if (carry < 0) {
                settlements.add(Settlements.payment(line.get(i).getKey(),
                        line.get(i + 1).getKey(), -carry));
            }
        }
        return settlements;
    }
}
