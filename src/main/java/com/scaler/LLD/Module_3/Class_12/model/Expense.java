package com.scaler.LLD.Module_3.Class_12.model;

import com.scaler.LLD.Module_3.Class_12.model.enums.ExpenseType;
import com.scaler.LLD.Module_3.Class_12.model.enums.UserExpenseType;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Who paid what and who owes what. Valid only if both sides add up to the total: the money paid
 * equals the shares owed. A null group means a non-group expense between users.
 */
public class Expense {
    private final int id;
    private final String description;
    private final int totalAmount;
    private final ExpenseType type;
    private final Group group;
    private final List<UserExpense> userExpenses;

    public Expense(int id, String description, ExpenseType type, Group group, List<UserExpense> userExpenses) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("An expense needs a description");
        }
        int paid = sum(userExpenses, UserExpenseType.PAID);
        int owed = sum(userExpenses, UserExpenseType.OWED);
        if (paid == 0 || paid != owed) {
            throw new IllegalArgumentException("Paid Rs " + paid + " but owed Rs " + owed + ": they must match");
        }
        Set<String> seen = new HashSet<>();
        for (UserExpense ue : userExpenses) {
            if (!seen.add(ue.user().getId() + "/" + ue.type())) {
                throw new IllegalArgumentException(ue.user() + " is listed twice as " + ue.type());
            }
            if (group != null && !group.isMember(ue.user())) {
                throw new IllegalArgumentException(ue.user() + " is not in group " + group);
            }
        }
        this.id = id;
        this.description = description;
        this.totalAmount = paid;
        this.type = type;
        this.group = group;
        this.userExpenses = List.copyOf(userExpenses);
        if (group != null) {
            group.addExpense(this);
        }
    }

    private static int sum(List<UserExpense> userExpenses, UserExpenseType type) {
        return userExpenses.stream().filter(ue -> ue.type() == type).mapToInt(UserExpense::amount).sum();
    }

    public boolean involves(User user) {
        return userExpenses.stream().anyMatch(ue -> ue.user() == user);
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public int getTotalAmount() { return totalAmount; }
    public ExpenseType getType() { return type; }
    public Group getGroup() { return group; }
    public List<UserExpense> getUserExpenses() { return userExpenses; }

    @Override
    public String toString() {
        return description + " (Rs " + totalAmount + (group == null ? "" : ", " + group) + ")";
    }
}
