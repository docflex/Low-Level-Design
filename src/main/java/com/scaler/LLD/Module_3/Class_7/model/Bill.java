package com.scaler.LLD.Module_3.Class_7.model;

import com.scaler.LLD.Module_3.Class_7.model.enums.BillStatus;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/** amount is whole rupees (an int): a double can't hold money exactly (0.1 + 0.2 != 0.3). */
public class Bill extends BaseEntity {
    private Token token;
    private Date exitTime;
    private int amount;
    private Gate exitGate;
    private Operator operator;
    private BillStatus billStatus;
    private List<Payment> payments = new ArrayList<>();

    public Bill(Token token, Date exitTime, int amount, Gate exitGate, Operator operator, BillStatus billStatus) {
        this.token = token;
        this.exitTime = exitTime;
        this.amount = amount;
        this.exitGate = exitGate;
        this.operator = operator;
        this.billStatus = billStatus;
    }

    public Token getToken() {
        return token;
    }

    public Date getExitTime() {
        return exitTime;
    }

    public int getAmount() {
        return amount;
    }

    public Gate getExitGate() {
        return exitGate;
    }

    public Operator getOperator() {
        return operator;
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
}
