package com.scaler.Splitwise.model;

import com.scaler.Splitwise.model.enums.UserExpenseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity(name = "user_expenses")
public class UserExpense extends BaseEntity {
    private int amount;

    @ManyToOne
    @JoinColumn(name = "expense_id")
    private Expense expense;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private UserExpenseType type;
}
