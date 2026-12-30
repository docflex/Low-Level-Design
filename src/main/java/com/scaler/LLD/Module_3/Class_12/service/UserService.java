package com.scaler.LLD.Module_3.Class_12.service;

import com.scaler.LLD.Module_3.Class_12.model.User;

import java.util.ArrayList;
import java.util.List;

/** R1, R2: register and update a profile (name, phone number, password). */
public class UserService {
    private final List<User> users = new ArrayList<>();

    public User register(String name, String phoneNumber, String password) {
        if (users.stream().anyMatch(u -> u.getPhoneNumber().equals(phoneNumber))) {
            throw new IllegalArgumentException("Phone number " + phoneNumber + " is already registered");
        }
        User user = new User(users.size() + 1, name, phoneNumber, Passwords.hash(password));
        users.add(user);
        return user;
    }

    public void updateProfile(User user, String name, String phoneNumber) {
        if (users.stream().anyMatch(u -> u != user && u.getPhoneNumber().equals(phoneNumber))) {
            throw new IllegalArgumentException("Phone number " + phoneNumber + " belongs to someone else");
        }
        user.setName(name);
        user.setPhoneNumber(phoneNumber);
    }

    public boolean login(String phoneNumber, String password) {
        return users.stream()
                .filter(u -> u.getPhoneNumber().equals(phoneNumber))
                .anyMatch(u -> Passwords.matches(password, u.getPasswordHash()));
    }
}
