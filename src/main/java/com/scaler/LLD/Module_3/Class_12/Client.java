package com.scaler.LLD.Module_3.Class_12;

import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.service.BalanceCalculator;
import com.scaler.LLD.Module_3.Class_12.service.ExpenseService;
import com.scaler.LLD.Module_3.Class_12.service.GroupService;
import com.scaler.LLD.Module_3.Class_12.service.SettleUpService;
import com.scaler.LLD.Module_3.Class_12.service.UserService;
import com.scaler.LLD.Module_3.Class_12.strategy.HeapSettleUp;

import java.util.List;
import java.util.Map;

/** Every requirement from class (R1-R13), one section each, on the design. */
public class Client {
    public static void main(String[] args) {
        UserService users = new UserService();
        GroupService groups = new GroupService();
        ExpenseService expenses = new ExpenseService();
        SettleUpService settleUp = new SettleUpService(expenses, new HeapSettleUp());

        System.out.println("=== R1, R2: register and update a profile ===");
        User asha = users.register("Asha", "98100 00001", "asha-pw");
        User ravi = users.register("Ravi", "98100 00002", "ravi-pw");
        User meera = users.register("Meera", "98100 00003", "meera-pw");
        User kabir = users.register("Kabir", "98100 00004", "kabir-pw");
        users.updateProfile(kabir, "Kabir S", "98100 00044");
        System.out.println("  " + kabir + ", " + kabir.getPhoneNumber() + ", password stored as a salted hash: "
                + kabir.getPasswordHash().substring(0, 12) + "...");
        System.out.println("  login with the right password: " + users.login("98100 00044", "kabir-pw")
                + ", wrong: " + users.login("98100 00044", "Kabir-pw"));
        attempt("register the same phone again", () -> users.register("Copy", "98100 00001", "x"));

        System.out.println("\n=== R4, R10: groups; only the creator (admin) changes members ===");
        Group trip = groups.createGroup(asha, "Goa Trip", ravi, meera);
        System.out.println("  " + trip + ": admin " + trip.getAdmin() + ", members " + trip.getMembers());
        attempt("Ravi adds Kabir", () -> trip.addMember(ravi, kabir));
        trip.addMember(asha, kabir);
        System.out.println("  Asha adds Kabir: members " + trip.getMembers());

        System.out.println("\n=== R3, R5: expenses -- in a group, or just between users ===");
        expenses.addExpense("Hotel", trip, Map.of(asha, 8000), Map.of(asha, 2000, ravi, 2000, meera, 2000, kabir, 2000));
        expenses.addExpense("Dinner", trip, Map.of(ravi, 1500, meera, 900), Map.of(asha, 600, ravi, 600, meera, 600, kabir, 600));
        expenses.addExpense("Movie (no group)", null, Map.of(meera, 600), Map.of(meera, 300, kabir, 300));
        attempt("an expense whose shares don't add up", () -> expenses.addExpense("Cab", trip, Map.of(asha, 1000),
                Map.of(asha, 300, ravi, 300)));
        attempt("an expense without a description", () -> expenses.addExpense(" ", null, Map.of(asha, 100), Map.of(ravi, 100)));

        System.out.println("\n=== R6: what each user owes (negative) or gets back (positive), overall ===");
        for (User u : List.of(asha, ravi, meera, kabir)) {
            int net = expenses.netBalance(u);
            System.out.println("  " + u + ": " + (net >= 0 ? "gets back Rs " + net : "owes Rs " + -net));
        }

        System.out.println("\n=== R7: Kabir's history; R8, R9: the group's history, members only ===");
        expenses.historyOf(kabir).forEach(e -> System.out.println("  Kabir: " + e));
        expenses.groupHistory(meera, trip).forEach(e -> System.out.println("  Goa Trip: " + e));
        User outsider = users.register("Zoya", "98100 00009", "zoya-pw");
        attempt("Zoya (not a member) reads the Goa Trip", () -> expenses.groupHistory(outsider, trip));

        System.out.println("\n=== R12, R13: settle the whole group, fewest payments we can ===");
        Map<User, Integer> before = new BalanceCalculator().netBalances(trip.getExpenses());
        System.out.println("  group balances (group expenses only): " + Balances.show(before));
        Balances.printRounds(before, settleUp.settleGroup(asha, trip));

        System.out.println("\n=== R11: Kabir settles up on his own (only Kabir must reach 0) ===");
        List<Transaction> kabirs = settleUp.settleUser(kabir);
        kabirs.forEach(t -> System.out.println("  " + t + "   (his Rs 300 to Meera is folded in)"));
        kabirs.forEach(t -> expenses.recordSettlement(t, null));
        System.out.println("  after paying: Kabir " + expenses.netBalance(kabir) + ", Asha " + expenses.netBalance(asha)
                + ", Meera " + expenses.netBalance(meera) + ", Ravi " + expenses.netBalance(ravi));
        System.out.println("  Design question: this payment spans the group and a non-group expense, so it was");
        System.out.println("  recorded outside the group -- the Goa Trip's own balances don't see it. Real apps");
        System.out.println("  record each payment against one group (or split it per group).");
    }

    private static void attempt(String what, Runnable action) {
        try {
            action.run();
            System.out.println("  " + what + ": ACCEPTED");
        } catch (RuntimeException e) {
            System.out.println("  " + what + ": refused -- " + e.getMessage());
        }
    }
}
