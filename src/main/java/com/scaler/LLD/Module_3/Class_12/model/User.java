package com.scaler.LLD.Module_3.Class_12.model;

import java.util.ArrayList;
import java.util.List;

/** A Splitwise user. The password is stored only as a salted hash (see Passwords). */
public class User {
    private final int id;
    private String name;
    private String phoneNumber;
    private final String passwordHash;
    private final List<Group> groups = new ArrayList<>();

    public User(int id, String name, String phoneNumber, String passwordHash) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.passwordHash = passwordHash;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPasswordHash() { return passwordHash; }
    public List<Group> getGroups() { return groups; }

    public void setName(String name) { this.name = name; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    @Override
    public String toString() { return name; }
}
