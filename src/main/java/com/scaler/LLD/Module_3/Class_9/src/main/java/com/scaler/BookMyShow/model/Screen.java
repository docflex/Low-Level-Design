package com.scaler.BookMyShow.model;

import com.scaler.BookMyShow.model.enums.Feature;
import com.scaler.BookMyShow.model.enums.ScreenStatus;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "screens")
public class Screen extends BaseEntity {
    private String name;

    @OneToMany(mappedBy = "screen")
    private List<Seat> seats = new ArrayList<>();

    @ElementCollection
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "screen_features", joinColumns = @JoinColumn(name = "screen_id"))
    @Column(name = "feature")
    private List<Feature> features = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private ScreenStatus status;

    @ManyToOne
    @JoinColumn(name = "theatre_id")
    private Theatre theatre;
}
