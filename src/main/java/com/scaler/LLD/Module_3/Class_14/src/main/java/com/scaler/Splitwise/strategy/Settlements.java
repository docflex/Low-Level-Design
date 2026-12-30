package com.scaler.Splitwise.strategy;

import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.User;
import com.scaler.Splitwise.model.UserExpense;
import com.scaler.Splitwise.model.enums.ExpenseType;
import com.scaler.Splitwise.model.enums.UserExpenseType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Shared by the strategies: balances in, one SETTLEMENT per payment out. */
final class Settlements {
    private Settlements() {
    }

    /**
     * PAID adds to a user's balance. OWED and SETTLED (money received in a
     * settlement) take away -- so recorded settlements keep the books at 0.
     */
    static Map<User, Integer> netBalances(List<Expense> expenses) {
        Map<User, Integer> netBalances = new HashMap<>();
        expenses.stream()
                .flatMap(expense -> expense.getExpenses().stream())
                .forEach(ue -> netBalances.merge(ue.getUser(),
                        ue.getType() == UserExpenseType.PAID
                                ? ue.getAmount() : -ue.getAmount(),
                        Integer::sum));
        int totalBalance = netBalances.values().stream()
                .mapToInt(Integer::intValue).sum();
        if (totalBalance != 0) {
            throw new IllegalStateException("Group expenses are not balanced");
        }
        return netBalances;
    }

    /** "from pays to": a SETTLEMENT expense where from PAID and to SETTLED. */
    static Expense payment(User from, User to, int amount) {
        Expense settlement = new Expense();
        settlement.setDescription(from.getName() + " pays " + to.getName());
        settlement.setType(ExpenseType.SETTLEMENT);
        settlement.setTotalAmount(amount);
        settlement.getExpenses().add(
                row(settlement, from, amount, UserExpenseType.PAID));
        settlement.getExpenses().add(
                row(settlement, to, amount, UserExpenseType.SETTLED));
        return settlement;
    }

    private static UserExpense row(Expense expense, User user, int amount,
                                   UserExpenseType type) {
        UserExpense userExpense = new UserExpense();
        userExpense.setExpense(expense);
        userExpense.setUser(user);
        userExpense.setAmount(amount);
        userExpense.setType(type);
        return userExpense;
    }
}
