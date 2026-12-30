package com.scaler.Splitwise.strategy;

import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Greedy with two max-heaps: the biggest debtor pays the biggest creditor,
 * and whoever still has a balance goes back into its heap.
 */
@Component
public class HeapSettleUp implements SettleUpStrategy {
    @Override
    public List<Expense> settleUp(List<Expense> expenses) {
        Map<User, Integer> netBalances = Settlements.netBalances(expenses);

        Comparator<UserAmountPair> biggestFirst =
                Comparator.comparing(UserAmountPair::amount).reversed()
                        .thenComparing(pair -> pair.user().getId());
        PriorityQueue<UserAmountPair> paidMaxHeap =
                new PriorityQueue<>(biggestFirst);
        PriorityQueue<UserAmountPair> owedMaxHeap =
                new PriorityQueue<>(biggestFirst);
        netBalances.forEach((user, amount) -> {
            if (amount > 0) {
                paidMaxHeap.add(new UserAmountPair(user, amount));
            } else if (amount < 0) {
                owedMaxHeap.add(new UserAmountPair(user, -amount));
            }
        });

        List<Expense> settlements = new ArrayList<>();
        while (!paidMaxHeap.isEmpty() && !owedMaxHeap.isEmpty()) {
            UserAmountPair highestPaid = paidMaxHeap.poll();
            UserAmountPair highestOwed = owedMaxHeap.poll();

            // highestOwed pays highestPaid as much as one of them needs
            int amount = Math.min(highestPaid.amount(), highestOwed.amount());
            settlements.add(Settlements.payment(
                    highestOwed.user(), highestPaid.user(), amount));

            if (highestPaid.amount() > amount) {
                paidMaxHeap.add(new UserAmountPair(
                        highestPaid.user(), highestPaid.amount() - amount));
            }
            if (highestOwed.amount() > amount) {
                owedMaxHeap.add(new UserAmountPair(
                        highestOwed.user(), highestOwed.amount() - amount));
            }
        }
        return settlements;
    }

    record UserAmountPair(User user, Integer amount) {
    }
}
