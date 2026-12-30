package com.scaler.Splitwise.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity(name = "splitwise_groups")
public class Group extends BaseEntity {
    private String name;

    @OneToMany(mappedBy = "group")
    private List<Expense> expenses = new ArrayList<>();

    @ManyToMany(mappedBy = "groups")
    private List<User> members = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private User admin;
}
