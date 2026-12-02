package com.scaler.LLD.Module_3.Class_2.schema;

/** Class -> table "batches", with a foreign key instructor_id pointing at instructors(id). */
public class Batch {
    private final String id;
    private final String name;

    public Batch(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
