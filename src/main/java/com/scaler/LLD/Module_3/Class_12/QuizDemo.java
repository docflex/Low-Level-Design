package com.scaler.LLD.Module_3.Class_12;

import com.scaler.LLD.Module_3.Class_12.model.Expense;
import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.service.ExpenseService;
import com.scaler.LLD.Module_3.Class_12.service.GroupService;
import com.scaler.LLD.Module_3.Class_12.service.SettleUpService;
import com.scaler.LLD.Module_3.Class_12.service.UserService;
import com.scaler.LLD.Module_3.Class_12.strategy.ChainSettleUp;
import com.scaler.LLD.Module_3.Class_12.strategy.HeapSettleUp;

import java.util.Map;

/** Quizzes 1-4 from class, run on the design. (Quiz 5 is in SettleUpWalkthroughDemo.) */
public class QuizDemo {
    public static void main(String[] args) {
        UserService users = new UserService();
        User a = users.register("A", "91000 00001", "pw");
        User b = users.register("B", "91000 00002", "pw");
        User c = users.register("C", "91000 00003", "pw");
        User d = users.register("D", "91000 00004", "pw");
        User e = users.register("E", "91000 00005", "pw");

        System.out.println("=== Quiz 1: A paid Rs 4000; shares A 1500, B 1500, C 500 ===");
        ExpenseService quiz1 = new ExpenseService();
        try {
            quiz1.addExpense("Dinner", null, Map.of(a, 4000), Map.of(a, 1500, b, 1500, c, 500));
            System.out.println("  accepted");
        } catch (IllegalArgumentException ex) {
            System.out.println("  rejected: " + ex.getMessage() + "  -> answer B");
        }

        System.out.println("\n=== Quiz 2: B owes A Rs 500, A owes C Rs 200; A marks only B's payment done ===");
        ExpenseService quiz2 = new ExpenseService();
        quiz2.addExpense("Lunch (A paid for B)", null, Map.of(a, 500), Map.of(b, 500));
        quiz2.addExpense("Cab (C paid for A)", null, Map.of(c, 200), Map.of(a, 200));
        System.out.println("  before: A " + quiz2.netBalance(a) + ", B " + quiz2.netBalance(b) + ", C " + quiz2.netBalance(c));
        quiz2.recordSettlement(new Transaction(b, a, 500), null);
        System.out.println("  after B pays A Rs 500: A " + quiz2.netBalance(a) + ", B " + quiz2.netBalance(b)
                + ", C " + quiz2.netBalance(c) + "  -> A still owes Rs 200 (answer B)");

        System.out.println("\n=== Quiz 3: P's extra amount (paid - owed) over three expenses ===");
        User pUser = users.register("P", "91000 00016", "pw");
        ExpenseService quiz3 = new ExpenseService();
        quiz3.addExpense("Expense 1", null, Map.of(a, 300), Map.of(pUser, 300));
        quiz3.addExpense("Expense 2", null, Map.of(pUser, 900), Map.of(pUser, 300, b, 600));
        quiz3.addExpense("Expense 3", null, Map.of(c, 100), Map.of(pUser, 100));
        System.out.println("  (0 - 300) + (900 - 300) + (0 - 100) = " + quiz3.netBalance(pUser)
                + "  -> P receives Rs 200 (answer A)");

        System.out.println("\n=== Quiz 4: can the chain pair people who never shared an expense? ===");
        Group flat = new GroupService().createGroup(a, "Flat", b, c, d, e);
        ExpenseService quiz4 = new ExpenseService();
        quiz4.addExpense("Groceries", flat, Map.of(a, 900), Map.of(a, 300, b, 300, c, 300));
        quiz4.addExpense("Movie", flat, Map.of(d, 600), Map.of(d, 200, e, 300, b, 100));
        quiz4.addExpense("Cab", flat, Map.of(b, 300), Map.of(c, 300));
        for (Expense ex : flat.getExpenses()) {
            System.out.println("  " + ex.getDescription() + ": C in it? " + ex.involves(c) + ", E in it? " + ex.involves(e));
        }
        SettleUpService settle = new SettleUpService(quiz4, new ChainSettleUp());
        System.out.println("  chain: " + settle.settleGroup(a, flat) + "  -> C pays E (answer B)");
        settle = new SettleUpService(quiz4, new HeapSettleUp());
        System.out.println("  heaps: " + settle.settleGroup(a, flat));
    }
}
