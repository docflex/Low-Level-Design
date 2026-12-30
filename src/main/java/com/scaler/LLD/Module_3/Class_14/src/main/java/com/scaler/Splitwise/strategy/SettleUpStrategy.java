package com.scaler.Splitwise.strategy;

import com.scaler.Splitwise.model.Expense;

import java.util.List;

public interface SettleUpStrategy {
    List<Expense> settleUp(List<Expense> expenses);
}
