package com.scaler.LLD.Module_3.Class_12.strategy;

import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The exact minimum, for comparison. Split the people into as many groups as
 * possible that each add up to 0: a group of k settles in k-1 payments, so
 * the total is N - (number of groups). Finding the best split means trying
 * subsets of subsets -- O(3^N) here -- which is why minimising payments is
 * NP-hard and apps use the greedy heaps instead.
 */
public class OptimalSettleUp implements SettleUpStrategy {
    private static final int MAX_PEOPLE = 15;
    private final SettleUpStrategy withinGroup = new HeapSettleUp();

    @Override
    public List<Transaction> settleUp(Map<User, Integer> balances) {
        List<User> people = balances.entrySet().stream()
                .filter(e -> e.getValue() != 0)
                .map(Map.Entry::getKey)
                .sorted(Comparator.comparing(User::getName))
                .toList();
        int n = people.size();
        if (n > MAX_PEOPLE) {
            throw new IllegalArgumentException(n + " people: too many to try");
        }

        int full = (1 << n) - 1;
        int[] sum = new int[full + 1];
        for (int mask = 1; mask <= full; mask++) {
            int low = Integer.numberOfTrailingZeros(mask);
            sum[mask] = sum[mask & (mask - 1)] + balances.get(people.get(low));
        }

        if (sum[full] != 0) {
            throw new IllegalArgumentException("Balances don't add up to 0");
        }

        // groups[mask]: most zero-sum groups the people in mask split into;
        // first[mask]: the group (containing mask's lowest person) to take
        int[] groups = new int[full + 1];
        int[] first = new int[full + 1];
        for (int mask = 1; mask <= full; mask++) {
            if (sum[mask] != 0) {
                continue;
            }
            groups[mask] = 1;
            first[mask] = mask;
            int low = mask & -mask;
            for (int sub = (mask - 1) & mask; sub > 0; sub = (sub - 1) & mask) {
                if ((sub & low) != 0 && sum[sub] == 0
                        && 1 + groups[mask ^ sub] > groups[mask]) {
                    groups[mask] = 1 + groups[mask ^ sub];
                    first[mask] = sub;
                }
            }
        }

        List<Transaction> transactions = new ArrayList<>();
        for (int mask = full; mask > 0; mask ^= first[mask]) {
            Map<User, Integer> group = new LinkedHashMap<>();
            for (int i = 0; i < n; i++) {
                if ((first[mask] & (1 << i)) != 0) {
                    group.put(people.get(i), balances.get(people.get(i)));
                }
            }
            transactions.addAll(withinGroup.settleUp(group));
        }
        return transactions;
    }
}
