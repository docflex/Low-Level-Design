package com.scaler.LLD.Module_3.Class_12.strategy;

import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Greedy with two max-heaps: the biggest creditor and the biggest debtor
 * settle first; whoever still has a balance goes back into its heap.
 * At most N-1 payments in O(N log N) -- often, not always, the minimum.
 */
public class HeapSettleUp implements SettleUpStrategy {
    private record Balance(User user, int amount) {
    }

    @Override
    public List<Transaction> settleUp(Map<User, Integer> balances) {
        Comparator<Balance> biggestFirst =
                Comparator.comparingInt(Balance::amount).reversed()
                        .thenComparing(b -> b.user().getName());
        PriorityQueue<Balance> creditors = new PriorityQueue<>(biggestFirst);
        PriorityQueue<Balance> debtors = new PriorityQueue<>(biggestFirst);
        balances.forEach((user, amount) -> {
            if (amount > 0) {
                creditors.add(new Balance(user, amount));
            } else if (amount < 0) {
                debtors.add(new Balance(user, -amount));
            }
        });

        List<Transaction> transactions = new ArrayList<>();
        while (!creditors.isEmpty() && !debtors.isEmpty()) {
            Balance creditor = creditors.poll();
            Balance debtor = debtors.poll();
            int amount = Math.min(creditor.amount(), debtor.amount());
            transactions.add(
                    new Transaction(debtor.user(), creditor.user(), amount));
            if (creditor.amount() > amount) {
                creditors.add(new Balance(creditor.user(),
                        creditor.amount() - amount));
            }
            if (debtor.amount() > amount) {
                debtors.add(new Balance(debtor.user(),
                        debtor.amount() - amount));
            }
        }
        return transactions;
    }
}
