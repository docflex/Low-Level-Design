package com.scaler.LLD.Module_3.Class_2.schema;

import java.util.ArrayList;
import java.util.List;

/**
 * Class -> table "instructors". Primitive attributes become columns (id, name, age).
 * The list of batches is NOT a column: each batch row stores instructor_id instead (1 : M).
 * See instructors_batches_schema.sql.
 */
public class Instructor {
    private final String id;
    private final String name;
    private final int age;
    private final List<Batch> batches = new ArrayList<>();

    public Instructor(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void addBatch(Batch batch) {
        batches.add(batch);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<Batch> getBatches() {
        return List.copyOf(batches);
    }
}
