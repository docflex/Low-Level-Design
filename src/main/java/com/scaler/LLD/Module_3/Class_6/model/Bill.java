package com.scaler.LLD.Module_3.Class_6.model;

import com.scaler.LLD.Module_3.Class_6.model.enums.BillStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** amount is whole rupees (an int): a double can't hold money exactly (0.1 + 0.2 != 0.3). */
public class Bill extends BaseEntity {
    private Token token;
    private LocalDateTime exitTime;
    private int amount;
    private Gate exitGate;
    private Operator operator;
    private BillStatus billStatus;
    private List<Payment> payments = new ArrayList<>();

    public Token getToken() {
        return token;
    }

    public void setToken(Token token) {
        this.token = token;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Gate getExitGate() {
        return exitGate;
    }

    public void setExitGate(Gate exitGate) {
        this.exitGate = exitGate;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public BillStatus getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(BillStatus billStatus) {
        this.billStatus = billStatus;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }
}
