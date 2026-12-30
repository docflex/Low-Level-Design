package com.scaler.LLD.Module_3.Class_12.strategy;

import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * Brute force: sort the balances, then everyone pays the next person in line
 * all they've collected so far. At most N-1 payments -- but people pay
 * strangers, and money flows through people who were owed only a little.
 */
public class ChainSettleUp implements SettleUpStrategy {
    @Override
    public List<Transaction> settleUp(Map<User, Integer> balances) {
        List<Map.Entry<User, Integer>> line = balances.entrySet().stream()
                .filter(e -> e.getValue() != 0)
                .sorted(Comparator.comparing((Map.Entry<User, Integer> e)
                                -> e.getValue())
                        .thenComparing(e -> e.getKey().getName()))
                .toList();

        List<Transaction> transactions = new ArrayList<>();
        int carry = 0;   // what person i must pass on: never positive
        for (int i = 0; i < line.size() - 1; i++) {
            carry += line.get(i).getValue();
            if (carry < 0) {
                transactions.add(new Transaction(line.get(i).getKey(),
                        line.get(i + 1).getKey(), -carry));
            }
        }
        return transactions;
    }
}
