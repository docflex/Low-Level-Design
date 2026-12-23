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
@Table(name = "regions")
public class Region extends BaseEntity {
    private String name;

    @OneToMany(mappedBy = "region")
    private List<Theatre> theatres = new ArrayList<>();
}
