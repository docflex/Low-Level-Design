package com.scaler.LLD.Module_3.Class_12.model;

import com.scaler.LLD.Module_3.Class_12.model.enums.UserExpenseType;

/** "user PAID amount" or "user OWED amount" -- one row of an expense. */
public record UserExpense(User user, int amount, UserExpenseType type) {
    public UserExpense {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amounts must be positive: " + amount);
        }
    }
}
