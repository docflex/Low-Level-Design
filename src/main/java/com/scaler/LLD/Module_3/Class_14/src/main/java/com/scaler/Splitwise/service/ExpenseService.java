package com.scaler.Splitwise.service;

import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.model.Group;
import com.scaler.Splitwise.model.User;
import com.scaler.Splitwise.model.UserExpense;
import com.scaler.Splitwise.model.enums.ExpenseType;
import com.scaler.Splitwise.model.enums.UserExpenseType;
import com.scaler.Splitwise.repository.ExpenseRepository;
import com.scaler.Splitwise.repository.UserExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final UserExpenseRepository userExpenseRepository;
    private final UserService userService;
    private final GroupService groupService;

    /** paid / owed: user id -> amount. groupId null: a non-group expense. */
    @Transactional
    public Expense addExpense(String description, Integer groupId,
                              Map<Integer, Integer> paid,
                              Map<Integer, Integer> owed) {
        int totalPaid = sum(paid);
        int totalOwed = sum(owed);
        if (totalPaid == 0 || totalPaid != totalOwed) {
            throw new IllegalArgumentException("Paid Rs " + totalPaid
                    + " but owed Rs " + totalOwed + ": they must match");
        }
        Group group = findGroupOrNone(groupId);
        Expense expense =
                save(description, totalPaid, ExpenseType.EXPENSE, group);
        paid.forEach((userId, amount) -> addRow(expense,
                member(group, userId), amount, UserExpenseType.PAID));
        owed.forEach((userId, amount) -> addRow(expense,
                member(group, userId), amount, UserExpenseType.OWED));
        return expense;
    }

    /** A payment that was made: the payer PAID, the receiver SETTLED. */
    @Transactional
    public Expense recordPayment(int fromId, int toId, int amount,
                                 Integer groupId) {
        Group group = findGroupOrNone(groupId);
        User from = member(group, fromId);
        User to = member(group, toId);
        Expense settlement = save(from.getName() + " pays " + to.getName(),
                amount, ExpenseType.SETTLEMENT, group);
        addRow(settlement, from, amount, UserExpenseType.PAID);
        addRow(settlement, to, amount, UserExpenseType.SETTLED);
        return settlement;
    }

    /** Positive: the user gets money back. Negative: the user owes. */
    @Transactional(readOnly = true)
    public int balance(int userId) {
        userService.findUser(userId);
        return userExpenseRepository.findAllByUserId(userId).stream()
                .mapToInt(ue -> ue.getType() == UserExpenseType.PAID
                        ? ue.getAmount() : -ue.getAmount())
                .sum();
    }

    private Expense save(String description, int total, ExpenseType type,
                         Group group) {
        if (description == null || description.isBlank() || total <= 0) {
            throw new IllegalArgumentException(
                    "An expense needs a description and an amount");
        }
        Expense expense = new Expense();
        expense.setDescription(description);
        expense.setTotalAmount(total);
        expense.setType(type);
        expense.setGroup(group);
        return expenseRepository.save(expense);
    }

    private void addRow(Expense expense, User user, int amount,
                        UserExpenseType type) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amounts must be positive");
        }
        UserExpense row = new UserExpense();
        row.setExpense(expense);
        row.setUser(user);
        row.setAmount(amount);
        row.setType(type);
        expense.getExpenses().add(userExpenseRepository.save(row));
    }

    private Group findGroupOrNone(Integer groupId) {
        return groupId == null ? null : groupService.findGroup(groupId);
    }

    private User member(Group group, int userId) {
        User user = userService.findUser(userId);
        if (group != null && !user.getGroups().contains(group)) {
            throw new IllegalArgumentException(
                    user.getName() + " is not in " + group.getName());
        }
        return user;
    }

    private static int sum(Map<Integer, Integer> amounts) {
        return amounts.values().stream().mapToInt(Integer::intValue).sum();
    }
}
