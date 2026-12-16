package com.scaler.LLD.Module_3.Class_6;

import com.scaler.LLD.Module_3.Class_6.util.NaiveJson;

import java.util.Set;

/**
 * Why bidirectional links are used sparingly: Floor -> spots -> each spot's floor -> the same Floor
 * -> spots -> ... is a cycle. Anything that follows every field -- turning the objects into JSON, or
 * a toString()/equals() generated over all fields -- never reaches the end.
 */
public class BidirectionalRecursionDemo {
    public static void main(String[] args) {
        SampleLot s = new SampleLot();

        System.out.println("=== 1. Floor G to JSON, following every field ===");
        try {
            NaiveJson.write(s.ground, Set.of());
            System.out.println("  finished?");
        } catch (IllegalStateException e) {
            System.out.println("  Floor G -> spots -> G1 -> floor -> Floor G -> spots -> ... : " + e.getMessage());
        }

        System.out.println("\n=== 2. Leave the back-reference ParkingSpot.floor out of the JSON ===");
        String json = NaiveJson.write(s.ground, Set.of("ParkingSpot.floor", "BaseEntity.createdAt", "BaseEntity.updatedAt",
                "BaseEntity.createdBy", "BaseEntity.updatedBy"));
        System.out.println("  " + json);
        System.out.println("  (audit columns left out too, to keep the line short)");

        System.out.println("\n=== 3. Starting from a token, the graph reaches the floor -- and loops there ===");
        try {
            NaiveJson.write(s.token, Set.of());
        } catch (IllegalStateException e) {
            System.out.println("  Token -> assignedSpot -> floor -> spots -> floor -> ... : " + e.getMessage());
        }
        System.out.println("  With Jackson the same cycle fails too: \"Infinite recursion (StackOverflowError)\" up to");
        System.out.println("  version 2.15, a nesting-depth error from 2.17 on. Fixes: @JsonManagedReference on");
        System.out.println("  Floor.spots + @JsonBackReference on ParkingSpot.floor, @JsonIgnore, or return DTOs.");
    }
}
