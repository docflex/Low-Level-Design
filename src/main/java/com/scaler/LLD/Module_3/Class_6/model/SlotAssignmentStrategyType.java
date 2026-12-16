package com.scaler.LLD.Module_3.Class_6.model;

/**
 * A lookup-table entity instead of an enum: one row (id + value) per strategy type, e.g.
 * 1 NEAREST, 2 LEAST_OCCUPIED_FLOOR. A new type is a new row, not a new constant in the code --
 * useful when the set of values keeps growing. Compare PaymentMode, a fixed set kept as an enum.
 */
public class SlotAssignmentStrategyType extends BaseEntity {
    private String value;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
