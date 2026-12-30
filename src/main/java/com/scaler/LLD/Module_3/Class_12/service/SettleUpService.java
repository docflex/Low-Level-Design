package com.scaler.LLD.Module_3.Class_12.service;

import com.scaler.LLD.Module_3.Class_12.model.Group;
import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.strategy.SettleUpStrategy;

import java.util.List;
import java.util.Map;

/** R11-R13: settle up one user, or a whole group, with any SettleUpStrategy. */
public class SettleUpService {
    private final ExpenseService expenseService;
    private final SettleUpStrategy strategy;
    private final BalanceCalculator calculator = new BalanceCalculator();

    public SettleUpService(ExpenseService expenseService, SettleUpStrategy strategy) {
        this.expenseService = expenseService;
        this.strategy = strategy;
    }

    /**
     * R12: payments that bring every member of the group to 0, counting only
     * the group's own expenses.
     */
    public List<Transaction> settleGroup(User requestedBy, Group group) {
        Map<User, Integer> balances =
                calculator.netBalances(expenseService.groupHistory(requestedBy, group));
        return strategy.settleUp(balances);
    }

    /**
     * R11: payments that bring this user to 0. Settles everyone in the user's
     * expenses, then keeps only the payments the user takes part in -- others
     * may stay unsettled.
     */
    public List<Transaction> settleUser(User user) {
        Map<User, Integer> balances =
                calculator.netBalances(expenseService.historyOf(user));
        return strategy.settleUp(balances).stream()
                .filter(t -> t.from() == user || t.to() == user)
                .toList();
    }
}
