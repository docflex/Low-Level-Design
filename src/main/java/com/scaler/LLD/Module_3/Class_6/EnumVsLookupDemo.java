package com.scaler.LLD.Module_3.Class_6;

import com.scaler.LLD.Module_3.Class_6.model.SlotAssignmentStrategyType;
import com.scaler.LLD.Module_3.Class_6.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_6.strategy.slot.SlotAssignmentStrategy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Enum or lookup-table class? A Java enum is a fixed set, known when the code is compiled. A
 * lookup-table entity (id + value) is a set of rows that can grow while the system runs -- though
 * a new type that needs new behaviour still needs code behind it.
 */
public class EnumVsLookupDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. PaymentMode is a Java enum: its values are fixed in the code ===");
        System.out.println("  PaymentMode.values() = " + Arrays.toString(PaymentMode.values()));
        try {
            PaymentMode.valueOf("CARD");
        } catch (IllegalArgumentException e) {
            System.out.println("  PaymentMode.valueOf(\"CARD\") -> IllegalArgumentException: adding CARD means a code change");
        }

        System.out.println("\n=== 2. SlotAssignmentStrategyType is a lookup table: its values are rows ===");
        List<SlotAssignmentStrategyType> rows = new ArrayList<>(List.of(row(1, "NEAREST"), row(2, "LEAST_OCCUPIED_FLOOR")));
        print(rows);
        rows.add(row(3, "EV_FIRST"));
        System.out.println("  a new client asks for EV_FIRST: one INSERT, no new constant, no recompile");
        print(rows);

        System.out.println("\n=== 3. A row names a type -- behaviour still needs code ===");
        Map<String, SlotAssignmentStrategy> implementations = Map.of(
                "NEAREST", named("nearest spot first"),
                "LEAST_OCCUPIED_FLOOR", named("emptiest floor first"));
        for (SlotAssignmentStrategyType type : rows) {
            SlotAssignmentStrategy strategy = implementations.get(type.getValue());
            System.out.println("  " + type.getValue() + " -> " + (strategy != null ? strategy
                    : "no implementation yet: refuse it clearly instead of guessing"));
        }
    }

    private static SlotAssignmentStrategyType row(int id, String value) {
        SlotAssignmentStrategyType type = new SlotAssignmentStrategyType();
        type.setId(id);
        type.setValue(value);
        return type;
    }

    private static void print(List<SlotAssignmentStrategyType> rows) {
        StringBuilder sb = new StringBuilder("  slot_assignment_strategy_types:");
        for (SlotAssignmentStrategyType t : rows) {
            sb.append("  ").append(t.getId()).append(' ').append(t.getValue());
        }
        System.out.println(sb);
    }

    private static SlotAssignmentStrategy named(String description) {
        return new SlotAssignmentStrategy() {
            @Override
            public String toString() {
                return description;
            }
        };
    }
}
