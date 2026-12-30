package com.scaler.LLD.Module_3.Class_12.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A group of users with shared expenses. Only the admin (its creator) changes the members. */
public class Group {
    private final int id;
    private final String name;
    private final User admin;
    private final List<User> members = new ArrayList<>();
    private final List<Expense> expenses = new ArrayList<>();

    public Group(int id, String name, User admin) {
        this.id = id;
        this.name = name;
        this.admin = admin;
        join(admin);
    }

    public void addMember(User requestedBy, User user) {
        requireAdmin(requestedBy);
        if (!members.contains(user)) {
            join(user);
        }
    }

    public void removeMember(User requestedBy, User user) {
        requireAdmin(requestedBy);
        if (user == admin) {
            throw new IllegalArgumentException("The admin can't be removed");
        }
        members.remove(user);
        user.getGroups().remove(this);
    }

    public boolean isMember(User user) {
        return members.contains(user);
    }

    void addExpense(Expense expense) {
        expenses.add(expense);
    }

    private void join(User user) {
        members.add(user);
        user.getGroups().add(this);
    }

    private void requireAdmin(User requestedBy) {
        if (requestedBy != admin) {
            throw new SecurityException(requestedBy + " is not the admin of " + name);
        }
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public User getAdmin() { return admin; }
    public List<User> getMembers() { return Collections.unmodifiableList(members); }
    public List<Expense> getExpenses() { return Collections.unmodifiableList(expenses); }

    @Override
    public String toString() { return name; }
}
