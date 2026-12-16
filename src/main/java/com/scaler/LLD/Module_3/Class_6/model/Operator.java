package com.scaler.LLD.Module_3.Class_6.model;

/** A gate operator (staff). The email is internal data: it should never reach a client in a response. */
public class Operator extends BaseEntity {
    private String employeeName;
    private String email;

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
