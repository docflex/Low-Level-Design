package com.scaler.BookMyShow.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User extends BaseEntity {
    @Column(unique = true)
    private String email;
    private String name;
    private String mobileNumber;
    private String password;

    @OneToMany(mappedBy = "user")
    @Builder.Default
    private List<Ticket> tickets = new ArrayList<>();
}