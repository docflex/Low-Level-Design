package com.scaler.LLD.Module_3.Class_12.service;

import com.scaler.LLD.Module_3.Class_12.model.Expense;
import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.model.UserExpense;
import com.scaler.LLD.Module_3.Class_12.model.enums.ExpenseType;
import com.scaler.LLD.Module_3.Class_12.model.enums.UserExpenseType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** R3-R9: add expenses (in a group or between users), histories, and what a user owes. */
public class ExpenseService {
    private final List<Expense> expenses = new ArrayList<>();
    private final BalanceCalculator calculator = new BalanceCalculator();

    /** paid: who paid what; owed: who owes what. group may be null (a non-group expense). */
    public Expense addExpense(String description, Group group, Map<User, Integer> paid, Map<User, Integer> owed) {
        List<UserExpense> rows = new ArrayList<>();
        paid.forEach((user, amount) -> rows.add(new UserExpense(user, amount, UserExpenseType.PAID)));
        owed.forEach((user, amount) -> rows.add(new UserExpense(user, amount, UserExpenseType.OWED)));
        Expense expense = new Expense(expenses.size() + 1, description, ExpenseType.EXPENSE, group, rows);
        expenses.add(expense);
        return expense;
    }

    /** A settle-up payment that was actually made: the payer PAID it, the receiver OWED it. */
    public Expense recordSettlement(Transaction t, Group group) {
        List<UserExpense> rows = List.of(new UserExpense(t.from(), t.amount(), UserExpenseType.PAID),
                new UserExpense(t.to(), t.amount(), UserExpenseType.OWED));
        Expense settlement = new Expense(expenses.size() + 1, t.toString(), ExpenseType.SETTLEMENT, group, rows);
        expenses.add(settlement);
        return settlement;
    }

    /** R7: every expense the user is part of. */
    public List<Expense> historyOf(User user) {
        return expenses.stream().filter(e -> e.involves(user)).toList();
    }

    /** R8, R9: a group's expenses -- for its members only. */
    public List<Expense> groupHistory(User requestedBy, Group group) {
        if (!group.isMember(requestedBy)) {
            throw new SecurityException(requestedBy + " is not a member of " + group);
        }
        return group.getExpenses();
    }

    /** R6: the user's net balance over everything: negative means they owe that much. */
    public int netBalance(User user) {
        return calculator.netBalances(historyOf(user)).getOrDefault(user, 0);
    }
}
