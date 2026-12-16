package com.scaler.LLD.Module_3.Class_6;

import com.scaler.LLD.Module_3.Class_6.model.BaseEntity;
import com.scaler.LLD.Module_3.Class_6.model.Bill;
import com.scaler.LLD.Module_3.Class_6.model.Floor;
import com.scaler.LLD.Module_3.Class_6.model.Gate;
import com.scaler.LLD.Module_3.Class_6.model.Operator;
import com.scaler.LLD.Module_3.Class_6.model.ParkingLot;
import com.scaler.LLD.Module_3.Class_6.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_6.model.Payment;
import com.scaler.LLD.Module_3.Class_6.model.Token;
import com.scaler.LLD.Module_3.Class_6.model.Vehicle;
import com.scaler.LLD.Module_3.Class_6.model.enums.ParkingSpotStatus;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The models from class, put together: every entity extends BaseEntity, the floor/spot link goes
 * both ways, and the audit columns record when and by whom a row was created and last changed.
 */
public class ModelsDemo {
    public static void main(String[] args) {
        System.out.println("=== 1. Every entity extends BaseEntity: an id + 4 audit columns ===");
        System.out.println("  BaseEntity: " + fieldNames(BaseEntity.class));
        for (Class<?> c : List.of(ParkingLot.class, Floor.class, ParkingSpot.class, Gate.class, Operator.class,
                Vehicle.class, Token.class, Bill.class, Payment.class)) {
            System.out.printf("  %-11s extends %-10s own fields: %s%n", c.getSimpleName(),
                    c.getSuperclass().getSimpleName(), fieldNames(c));
        }
        System.out.println("  Vehicle: " + Vehicle.class.getDeclaredFields().length + " fields of its own + "
                + BaseEntity.class.getDeclaredFields().length + " inherited = "
                + (Vehicle.class.getDeclaredFields().length + BaseEntity.class.getDeclaredFields().length));

        SampleLot s = new SampleLot();
        System.out.println("\n=== 2. A small lot built from the models ===");
        for (Floor floor : s.lot.getFloors()) {
            System.out.println("  floor " + floor.getFloorNumber() + ": " + floor.getSpots().stream()
                    .map(p -> p.getSpotNumber() + " " + p.getVehicleType() + " " + p.getParkingSpotStatus())
                    .collect(Collectors.joining(", ")));
        }
        for (Gate gate : s.lot.getGates()) {
            System.out.println("  gate " + gate.getGateName() + " " + gate.getGateType() + ", operator "
                    + gate.getOperator().getEmployeeName());
        }

        System.out.println("\n=== 3. Both directions: floor -> its spots, and spot -> its floor ===");
        System.out.println("  floor G has " + s.ground.getSpots().size() + " spots; spot G2 is on floor "
                + s.g2.getFloor().getFloorNumber() + " (one step, no search) -- Floor.addSpot() set both sides");

        System.out.println("\n=== 4. The audit columns over spot G3's life ===");
        print("created", s.g3);
        s.g3.setParkingSpotStatus(ParkingSpotStatus.OCCUPIED);
        SampleLot.touched(s.g3, "gate-E1", SampleLot.at(11, 5));
        print("a car parks", s.g3);
        s.g3.setParkingSpotStatus(ParkingSpotStatus.EMPTY);
        SampleLot.touched(s.g3, "gate-X1", SampleLot.at(13, 30));
        print("the car leaves", s.g3);
        System.out.println("  the 11:05 change is gone: these columns keep only the LAST change. To answer");
        System.out.println("  \"who occupied G3 at noon?\" you need a history (audit) table with one row per change.");

        System.out.println("\n=== 5. A token and its bill, paid in two parts (money as whole rupees) ===");
        System.out.println("  token " + s.token.getTokenNumber() + ": " + s.token.getVehicle().getVehicleNumber() + " on spot "
                + s.token.getAssignedSpot().getSpotNumber() + ", floor " + s.token.getParkingFloor().getFloorNumber()
                + ", entered " + s.token.getEntryTime().toLocalTime() + " at " + s.token.getEntryGate().getGateName()
                + " (operator " + s.token.getOperator().getEmployeeName() + ")");
        int paid = s.bill.getPayments().stream().mapToInt(Payment::getAmount).sum();
        System.out.println("  bill: Rs " + s.bill.getAmount() + ", payments " + s.bill.getPayments().stream()
                .map(p -> p.getMode() + " Rs " + p.getAmount()).collect(Collectors.joining(" + ")) + " = Rs " + paid
                + ", status " + s.bill.getBillStatus());
    }

    private static void print(String event, BaseEntity e) {
        System.out.printf("  %-15s createdAt %s by %-6s | updatedAt %s by %s%n", event + ":", e.getCreatedAt().toLocalTime(),
                e.getCreatedBy(), e.getUpdatedAt().toLocalTime(), e.getUpdatedBy());
    }

    private static String fieldNames(Class<?> c) {
        return Arrays.stream(c.getDeclaredFields()).filter(f -> !Modifier.isStatic(f.getModifiers()))
                .map(Field::getName).collect(Collectors.joining(", "));
    }
}
