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
import com.scaler.LLD.Module_3.Class_6.model.enums.BillStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.GateStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.GateType;
import com.scaler.LLD.Module_3.Class_6.model.enums.ParkingLotStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_6.model.enums.PaymentStatus;
import com.scaler.LLD.Module_3.Class_6.model.enums.VehicleType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * A small lot built from the models, as the demos use it:
 *   Floor G: G1 (TWO_WHEELER), G2 (FOUR_WHEELER), G3 (FOUR_WHEELER)
 *   Gates:   E1 (ENTRY, Ravi), X1 (EXIT, Meena)
 *   One car parked on G2 since 10:15 (token T-001), billed at 12:40 (Rs 60), paid in two parts.
 */
public final class SampleLot {
    public final Operator ravi = created(new Operator(), 1, "admin", at(8, 0));
    public final Operator meena = created(new Operator(), 2, "admin", at(8, 0));
    public final Gate entry = created(new Gate(), 1, "admin", at(8, 0));
    public final Gate exit = created(new Gate(), 2, "admin", at(8, 0));
    public final Floor ground = created(new Floor(), 1, "admin", at(8, 0));
    public final ParkingSpot g1 = spot(1, "G1", VehicleType.TWO_WHEELER);
    public final ParkingSpot g2 = spot(2, "G2", VehicleType.FOUR_WHEELER);
    public final ParkingSpot g3 = spot(3, "G3", VehicleType.FOUR_WHEELER);
    public final ParkingLot lot = created(new ParkingLot(), 1, "admin", at(8, 0));
    public final Vehicle car = created(new Vehicle(), 1, "gate-E1", at(10, 15));
    public final Token token = created(new Token(), 1, "gate-E1", at(10, 15));
    public final Bill bill = created(new Bill(), 1, "gate-X1", at(12, 40));

    public SampleLot() {
        ravi.setEmployeeName("Ravi");
        ravi.setEmail("ravi.k@citycentre-parking.example");
        meena.setEmployeeName("Meena");
        meena.setEmail("meena.s@citycentre-parking.example");
        gate(entry, "E1", GateType.ENTRY, ravi);
        gate(exit, "X1", GateType.EXIT, meena);
        ground.setFloorNumber("G");
        for (ParkingSpot s : List.of(g1, g2, g3)) {
            ground.addSpot(s);
        }
        lot.setFloors(List.of(ground));
        lot.setGates(List.of(entry, exit));
        lot.setParkingLotStatus(ParkingLotStatus.OPEN);
        lot.setAllowedVehicleTypes(List.of(VehicleType.TWO_WHEELER, VehicleType.FOUR_WHEELER));

        car.setOwnerName("Asha");
        car.setVehicleNumber("KA-01-1111");
        car.setVehicleType(VehicleType.FOUR_WHEELER);
        token.setTokenNumber("T-001");
        token.setEntryTime(at(10, 15));
        token.setVehicle(car);
        token.setAssignedSpot(g2);
        token.setParkingFloor(g2.getFloor());
        token.setEntryGate(entry);
        token.setOperator(entry.getOperator());
        g2.setParkingSpotStatus(ParkingSpotStatus.OCCUPIED);
        touched(g2, "gate-E1", at(10, 15));

        bill.setToken(token);
        bill.setExitTime(at(12, 40));
        bill.setAmount(60);
        bill.setExitGate(exit);
        bill.setOperator(exit.getOperator());
        bill.setBillStatus(BillStatus.GENERATED);
        bill.getPayments().add(payment(1, PaymentMode.CASH, 20, null));
        bill.getPayments().add(payment(2, PaymentMode.UPI, 40, "UPI-REF-7781"));
        bill.setBillStatus(BillStatus.PAID);
        touched(bill, "gate-X1", at(12, 42));
    }

    public static LocalDateTime at(int hour, int minute) {
        return LocalDateTime.of(LocalDate.of(2026, 12, 16), LocalTime.of(hour, minute));
    }

    /** Sets the id and the audit columns of a new row: created and last updated by the same person. */
    public static <T extends BaseEntity> T created(T entity, int id, String by, LocalDateTime when) {
        entity.setId(id);
        entity.setCreatedAt(when);
        entity.setCreatedBy(by);
        entity.setUpdatedAt(when);
        entity.setUpdatedBy(by);
        return entity;
    }

    /** Records a change: only the LAST change is kept in these columns. */
    public static void touched(BaseEntity entity, String by, LocalDateTime when) {
        entity.setUpdatedAt(when);
        entity.setUpdatedBy(by);
    }

    private ParkingSpot spot(int id, String number, VehicleType type) {
        ParkingSpot s = created(new ParkingSpot(), id, "admin", at(8, 0));
        s.setSpotNumber(number);
        s.setVehicleType(type);
        s.setParkingSpotStatus(ParkingSpotStatus.EMPTY);
        return s;
    }

    private static void gate(Gate gate, String name, GateType type, Operator operator) {
        gate.setGateName(name);
        gate.setGateType(type);
        gate.setOperator(operator);
        gate.setGateStatus(GateStatus.OPEN);
    }

    private static Payment payment(int id, PaymentMode mode, int amount, String reference) {
        Payment p = created(new Payment(), id, "gate-X1", at(12, 41));
        p.setMode(mode);
        p.setStatus(PaymentStatus.SUCCESS);
        p.setAmount(amount);
        p.setReferenceNumber(reference);
        p.setTime(at(12, 41));
        return p;
    }
}
