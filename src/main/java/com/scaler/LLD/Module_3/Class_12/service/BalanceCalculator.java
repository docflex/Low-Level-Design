package com.scaler.LLD.Module_3.Class_12.service;

import com.scaler.LLD.Module_3.Class_12.model.Expense;
import com.scaler.LLD.Module_3.Class_12.model.User;
import com.scaler.LLD.Module_3.Class_12.model.UserExpense;
import com.scaler.LLD.Module_3.Class_12.model.enums.UserExpenseType;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Step 1 of every settle-up: each person's net balance, everything they PAID
 * minus everything they OWED (their "extra amount"). Positive: they get money
 * back; negative: they pay. All balances must add up to 0.
 */
public class BalanceCalculator {
    public Map<User, Integer> netBalances(List<Expense> expenses) {
        Map<User, Integer> balances = new LinkedHashMap<>();
        for (Expense expense : expenses) {
            for (UserExpense ue : expense.getUserExpenses()) {
                int signed = ue.type() == UserExpenseType.PAID
                        ? ue.amount() : -ue.amount();
                balances.merge(ue.user(), signed, Integer::sum);
            }
        }
        int total = balances.values().stream()
                .mapToInt(Integer::intValue).sum();
        if (total != 0) {
            throw new IllegalStateException("Balances add up to " + total);
        }
        return balances;
    }
}
