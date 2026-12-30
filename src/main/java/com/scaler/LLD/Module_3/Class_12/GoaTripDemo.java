package com.scaler.LLD.Module_3.Class_12;

import com.scaler.LLD.Module_3.Class_12.model.Expense;
import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.model.UserExpense;
import com.scaler.LLD.Module_3.Class_12.model.enums.UserExpenseType;
import com.scaler.LLD.Module_3.Class_12.service.BalanceCalculator;
import com.scaler.LLD.Module_3.Class_12.service.ExpenseService;
import com.scaler.LLD.Module_3.Class_12.service.GroupService;
import com.scaler.LLD.Module_3.Class_12.service.UserService;
import com.scaler.LLD.Module_3.Class_12.strategy.ChainSettleUp;
import com.scaler.LLD.Module_3.Class_12.strategy.HeapSettleUp;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The Goa trip exercise from class: four expenses between A, B, C and D, where several people
 * pay and several owe. Work out the final balances yourself first -- then run this.
 */
public class GoaTripDemo {
    public static void main(String[] args) {
        UserService users = new UserService();
        User a = users.register("A", "90000 00001", "pw-a");
        User b = users.register("B", "90000 00002", "pw-b");
        User c = users.register("C", "90000 00003", "pw-c");
        User d = users.register("D", "90000 00004", "pw-d");
        Group goa = new GroupService().createGroup(a, "Goa Trip", b, c, d);
        ExpenseService expenses = new ExpenseService();

        expenses.addExpense("1. Casino", goa, Map.of(a, 4000, b, 5000),
                Map.of(a, 2500, b, 2500, c, 3000, d, 1000));
        expenses.addExpense("2. Hotel", goa, Map.of(c, 6000, d, 2000),
                Map.of(a, 2000, b, 2000, c, 2000, d, 2000));
        expenses.addExpense("3. Scooter rental", goa, Map.of(a, 3000),
                Map.of(a, 750, b, 750, c, 750, d, 750));
        expenses.addExpense("4. Seafood dinner", goa, Map.of(b, 600, d, 1900),
                Map.of(b, 400, c, 1500, d, 600));

        System.out.println("=== 1: each expense, as paid - owed per person (A skipped the dinner) ===");
        List<User> people = List.of(a, b, c, d);
        for (Expense e : goa.getExpenses()) {
            StringBuilder line = new StringBuilder(String.format("  %-18s Rs %5d |", e.getDescription(), e.getTotalAmount()));
            for (User u : people) {
                line.append(String.format(" %s %+6d", u, net(e, u)));
            }
            System.out.println(line);
        }

        System.out.println("\n=== 2: final balances (paid - owed over all four) ===");
        Map<User, Integer> balances = new BalanceCalculator().netBalances(goa.getExpenses());
        System.out.println("  " + Balances.show(balances));
        int total = balances.values().stream().mapToInt(Integer::intValue).sum();
        System.out.println("  check: they add up to " + total);

        System.out.println("\n=== 3: settle up, chain (brute force) vs two heaps (greedy) ===");
        System.out.println("  chain:");
        Balances.printRounds(balances, new ChainSettleUp().settleUp(balances));
        System.out.println("  heaps:");
        Balances.printRounds(balances, new HeapSettleUp().settleUp(balances));
        System.out.println("  (Only A is owed money, so every plan needs 3 payments -- the minimum here.");
        System.out.println("   The chain still makes D pass on Rs 1700 although D only owed Rs 450.)");
    }

    private static int net(Expense e, User u) {
        int net = 0;
        for (UserExpense ue : e.getUserExpenses()) {
            if (ue.user() == u) {
                net += ue.type() == UserExpenseType.PAID ? ue.amount() : -ue.amount();
            }
        }
        return net;
    }
}
