package com.scaler.LLD.Module_3.Class_12;

import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.service.BalanceCalculator;
import com.scaler.LLD.Module_3.Class_12.service.ExpenseService;
import com.scaler.LLD.Module_3.Class_12.service.SettleUpService;
import com.scaler.LLD.Module_3.Class_12.strategy.ChainSettleUp;
import com.scaler.LLD.Module_3.Class_12.strategy.HeapSettleUp;
import com.scaler.LLD.Module_3.Class_12.strategy.OptimalSettleUp;

import java.util.List;
import java.util.Map;

/**
 * The settle-up algorithms from class, round by round: why the chain is bad for people, how the
 * two heaps work, a walk-along example, and a case where greedy is not the minimum.
 */
public class SettleUpWalkthroughDemo {
    public static void main(String[] args) {
        User a = Balances.person("A"), b = Balances.person("B"), c = Balances.person("C"), d = Balances.person("D");

        System.out.println("=== 0: three friends -- settle one person, settle everyone, simplify ===");
        Group trio = new Group(1, "Friends", a);
        trio.addMember(a, b);
        trio.addMember(a, c);
        ExpenseService expenses = new ExpenseService();
        expenses.addExpense("Dinner", trio, Map.of(a, 900), Map.of(a, 300, b, 300, c, 300));
        expenses.addExpense("Taxi", trio, Map.of(b, 300), Map.of(b, 150, c, 150));
        Map<User, Integer> friends = new BalanceCalculator().netBalances(trio.getExpenses());
        System.out.println("  balances: " + Balances.show(friends) + "  (3 debts: B->A 300, C->A 300, C->B 150)");
        SettleUpService settle = new SettleUpService(expenses, new HeapSettleUp());
        System.out.println("  C settles up alone: " + settle.settleUser(c));
        System.out.println("  everyone settles up (simplified): " + settle.settleGroup(a, trio));

        System.out.println("\n=== 1: the chain is correct but confusing: A +600, B +300, C +50, D -950 ===");
        Map<User, Integer> ux = Balances.of(a, 600, b, 300, c, 50, d, -950);
        Balances.printRounds(ux, new ChainSettleUp().settleUp(ux));
        System.out.println("  C was owed Rs 50, yet receives Rs 950 and must pass Rs 900 on to B.");

        System.out.println("\n=== 2: two heaps on the same balances: biggest debtor pays biggest creditor ===");
        Balances.printRounds(ux, new HeapSettleUp().settleUp(ux));
        System.out.println("  D pays each creditor directly; nobody passes money on.");

        System.out.println("\n=== 3: walk-along: P +700, Q +400, R +100, S -500, T -400, U -300 ===");
        User p = Balances.person("P"), q = Balances.person("Q"), r = Balances.person("R");
        User s = Balances.person("S"), t = Balances.person("T"), u = Balances.person("U");
        Map<User, Integer> walk = Balances.of(p, 700, q, 400, r, 100, s, -500, t, -400, u, -300);
        Balances.printRounds(walk, new HeapSettleUp().settleUp(walk));
        System.out.println("  exact minimum: " + new OptimalSettleUp().settleUp(walk).size()
                + " payments ({Q, T} and {P, R, S, U} each add up to 0)");

        System.out.println("\n=== 4: Quiz 5: X +900, Y +300, Z -1200 ===");
        User x = Balances.person("X"), y = Balances.person("Y"), z = Balances.person("Z");
        Map<User, Integer> quiz5 = Balances.of(x, 900, y, 300, z, -1200);
        Balances.printRounds(quiz5, new HeapSettleUp().settleUp(quiz5));

        System.out.println("\n=== 5: greedy is not always the minimum (why the requirement says \"try\") ===");
        User e = Balances.person("E"), f = Balances.person("F");
        Map<User, Integer> tricky = Balances.of(a, 200, b, 600, c, 900, d, 500, e, -700, f, -1500);
        System.out.println("  balances: " + Balances.show(tricky));
        List<Transaction> greedy = new HeapSettleUp().settleUp(tricky);
        System.out.println("  greedy heaps:");
        Balances.printRounds(tricky, greedy);
        List<Transaction> best = new OptimalSettleUp().settleUp(tricky);
        System.out.println("  exact minimum (tries every way to split into zero-sum groups):");
        Balances.printRounds(tricky, best);
        System.out.println("  {A, D, E} and {B, C, F} each add up to 0: 2 + 2 = 4 payments instead of 5.");
    }
}
