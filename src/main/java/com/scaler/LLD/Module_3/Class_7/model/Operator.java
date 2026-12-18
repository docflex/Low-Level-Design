package com.scaler.LLD.Module_3.Class_7.model;

import java.util.Date;

public class Operator extends BaseEntity {
    private String employeeName;
    private String email;
    private Date shiftStart;
    private Date shiftEnd;

    public Operator(String employeeName, String email, Date shiftStart, Date shiftEnd) {
        this.employeeName = employeeName;
        this.email = email;
        this.shiftStart = shiftStart;
        this.shiftEnd = shiftEnd;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmail() {
        return email;
    }

    public Date getShiftStart() {
        return shiftStart;
    }

    public Date getShiftEnd() {
        return shiftEnd;
    }
}
