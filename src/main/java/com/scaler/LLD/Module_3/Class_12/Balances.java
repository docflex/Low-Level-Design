package com.scaler.LLD.Module_3.Class_12;

import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Small printing helpers shared by the demos. */
final class Balances {
    private Balances() {
    }

    static Map<User, Integer> of(Object... userAmountPairs) {
        Map<User, Integer> balances = new LinkedHashMap<>();
        for (int i = 0; i < userAmountPairs.length; i += 2) {
            balances.put((User) userAmountPairs[i], (Integer) userAmountPairs[i + 1]);
        }
        return balances;
    }

    static User person(String name) {
        return new User(name.hashCode(), name, "-", "-");
    }

    static String show(Map<User, Integer> balances) {
        return balances.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(java.util.Comparator.comparing(User::getName)))
                .map(e -> e.getKey() + " " + (e.getValue() > 0 ? "+" : "") + e.getValue())
                .collect(Collectors.joining(", "));
    }

    /** Applies the payments one by one and prints what is left after each. */
    static void printRounds(Map<User, Integer> start, List<Transaction> transactions) {
        Map<User, Integer> left = new LinkedHashMap<>(start);
        int round = 1;
        for (Transaction t : transactions) {
            left.merge(t.from(), t.amount(), Integer::sum);
            left.merge(t.to(), -t.amount(), Integer::sum);
            System.out.printf("  round %d: %-24s -> left: %s%n", round++, t, show(left));
        }
        boolean settled = left.values().stream().allMatch(v -> v == 0);
        System.out.println("  " + transactions.size() + " payment(s); everyone at 0: " + settled);
    }
}
