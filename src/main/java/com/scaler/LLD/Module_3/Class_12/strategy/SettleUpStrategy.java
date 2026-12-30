package com.scaler.LLD.Module_3.Class_12.strategy;

import com.scaler.LLD.Module_3.Class_12.model.Transaction;
import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.List;
import java.util.Map;

/** Turns net balances (+ gets money, - pays money) into payments to 0. */
public interface SettleUpStrategy {
    List<Transaction> settleUp(Map<User, Integer> balances);
}
