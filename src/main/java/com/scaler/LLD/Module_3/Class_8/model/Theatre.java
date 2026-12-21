package com.scaler.LLD.Module_3.Class_8.model;

import com.scaler.LLD.Module_3.Class_8.model.enums.Feature;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** R3: a theatre has many screens. */
public class Theatre extends BaseEntity {
    private final String name;
    private final City city;
    private final List<Screen> screens = new ArrayList<>();

    Theatre(String name, City city) {
        this.name = name;
        this.city = city;
    }

    public Screen addScreen(String screenName, List<Feature> features) {
        Screen screen = new Screen(screenName, features);
        screens.add(screen);
        return screen;
    }

    public String getName() {
        return name;
    }

    public City getCity() {
        return city;
    }

    public List<Screen> getScreens() {
        return Collections.unmodifiableList(screens);
    }
}
