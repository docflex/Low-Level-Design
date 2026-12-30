package com.scaler.Splitwise.model;

import com.scaler.Splitwise.model.enums.ExpenseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity(name = "expenses")
public class Expense extends BaseEntity {
    private String description;
    private int totalAmount;

    @OneToMany(mappedBy = "expense")
    private List<UserExpense> expenses = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private ExpenseType type;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group group;
}
