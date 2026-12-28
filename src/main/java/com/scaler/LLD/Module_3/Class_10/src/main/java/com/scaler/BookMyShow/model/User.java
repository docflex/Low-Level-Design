package com.scaler.BookMyShow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User extends BaseEntity {
    private String email;
    private String name;
    private String mobileNumber;

    @OneToMany(mappedBy = "user")
    private List<Ticket> tickets = new ArrayList<>();
}