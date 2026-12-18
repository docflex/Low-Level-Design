package com.scaler.LLD.Module_3.Class_7.homework;

import com.scaler.LLD.Module_3.Class_7.controller.TokenController;
import com.scaler.LLD.Module_3.Class_7.dto.request.IssueTicketRequestDTO;
import com.scaler.LLD.Module_3.Class_7.dto.response.IssueTicketResponseDTO;
import com.scaler.LLD.Module_3.Class_7.homework.bill.BillController;
import com.scaler.LLD.Module_3.Class_7.homework.bill.BillRepository;
import com.scaler.LLD.Module_3.Class_7.homework.bill.BillService;
import com.scaler.LLD.Module_3.Class_7.homework.bill.GenerateBillRequestDTO;
import com.scaler.LLD.Module_3.Class_7.homework.bill.GenerateBillResponseDTO;
import com.scaler.LLD.Module_3.Class_7.homework.bill.HourlyFeeStrategy;
import com.scaler.LLD.Module_3.Class_7.homework.payment.PaymentController;
import com.scaler.LLD.Module_3.Class_7.homework.payment.PaymentRepository;
import com.scaler.LLD.Module_3.Class_7.homework.payment.PaymentRequestDTO;
import com.scaler.LLD.Module_3.Class_7.homework.payment.PaymentService;
import com.scaler.LLD.Module_3.Class_7.model.Floor;
import com.scaler.LLD.Module_3.Class_7.model.Gate;
import com.scaler.LLD.Module_3.Class_7.model.Operator;
import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateType;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.PaymentMode;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_7.repository.GateRepository;
import com.scaler.LLD.Module_3.Class_7.repository.ParkingSpotRepository;
import com.scaler.LLD.Module_3.Class_7.repository.TokenRepository;
import com.scaler.LLD.Module_3.Class_7.repository.VehicleRepository;
import com.scaler.LLD.Module_3.Class_7.service.TokenService;
import com.scaler.LLD.Module_3.Class_7.strategy.slot.NearestSpotStrategy;

import java.time.Clock;
import java.time.Duration;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Homework: the Generate Bill and Payment APIs, on top of issueToken(). A car enters, leaves 2h 40m
 * later (the bill service's clock runs 160 minutes ahead), and pays in two parts. Then every refusal.
 */
public class HomeworkDemo {
    public static void main(String[] args) {
        GateRepository gates = new GateRepository();
        VehicleRepository vehicles = new VehicleRepository();
        ParkingSpotRepository spots = new ParkingSpotRepository();
        TokenRepository tokens = new TokenRepository();
        BillRepository bills = new BillRepository();
        PaymentRepository payments = new PaymentRepository();

        Operator rehber = new Operator("Rehber", "rehber@parking.in", new Date(), new Date());
        gates.save(new Gate("E1", GateType.ENTRY, rehber, GateStatus.OPEN));
        gates.save(new Gate("X1", GateType.EXIT, rehber, GateStatus.OPEN));
        Floor floor = new Floor();
        floor.setFloorName("Ground");
        ParkingSpot a1 = new ParkingSpot("A1", VehicleType.FOUR_WHEELER, ParkingSpotStatus.EMPTY, floor);
        floor.setSpots(List.of(a1));
        spots.save(a1);

        Clock twoHoursFortyLater = Clock.offset(Clock.systemUTC(), Duration.ofMinutes(160));
        TokenController tokenController = new TokenController(
                new TokenService(gates, vehicles, new NearestSpotStrategy(), spots, tokens));
        BillController billController = new BillController(new BillService(tokens, gates, spots, bills,
                new HourlyFeeStrategy(Map.of(VehicleType.TWO_WHEELER, 10, VehicleType.THREE_WHEELER, 15,
                        VehicleType.FOUR_WHEELER, 20)), twoHoursFortyLater));
        PaymentController paymentController = new PaymentController(
                new PaymentService(bills, payments, twoHoursFortyLater), bills);

        System.out.println("=== 1. A car enters at E1 ===");
        IssueTicketResponseDTO ticket = tokenController.issueToken(
                new IssueTicketRequestDTO("Abhishek", "HR225A1234", VehicleType.FOUR_WHEELER, "E1"));
        System.out.println("  spot " + ticket.getSpotNumber() + ", token " + ticket.getTokenNumber());

        System.out.println("\n=== 2. Generate Bill: token number + exit gate X1, 2h 40m later ===");
        GenerateBillResponseDTO bill = billController.generateBill(new GenerateBillRequestDTO(ticket.getTokenNumber(), "X1"));
        System.out.println("  " + bill + "  (3 started hours x Rs 20)");
        System.out.println("  spot A1 is " + a1.getParkingSpotStatus() + " again");

        System.out.println("\n=== 3. Payment: Rs 20 in cash, then the rest by UPI ===");
        System.out.println("  " + paymentController.pay(new PaymentRequestDTO(bill.getBillId(), 20, PaymentMode.CASH)));
        System.out.println("  " + paymentController.pay(new PaymentRequestDTO(bill.getBillId(), 40, PaymentMode.UPI)));

        System.out.println("\n=== 4. What gets refused ===");
        attempt("a bill for an unknown token", () -> billController.generateBill(new GenerateBillRequestDTO("no-such-token", "X1")));
        attempt("a bill at an entry gate", () -> billController.generateBill(new GenerateBillRequestDTO(ticket.getTokenNumber(), "E1")));
        attempt("a second bill for the same token", () -> billController.generateBill(new GenerateBillRequestDTO(ticket.getTokenNumber(), "X1")));
        attempt("paying a bill that is already paid", () -> paymentController.pay(new PaymentRequestDTO(bill.getBillId(), 10, PaymentMode.CASH)));
        attempt("paying a bill that doesn't exist", () -> paymentController.pay(new PaymentRequestDTO(99, 10, PaymentMode.CASH)));
        attempt("paying Rs 0", () -> paymentController.pay(new PaymentRequestDTO(bill.getBillId(), 0, PaymentMode.CASH)));

        System.out.println("\n=== 5. Overpaying, on a fresh visit ===");
        IssueTicketResponseDTO second = tokenController.issueToken(
                new IssueTicketRequestDTO("Varun", "WB012J1234", VehicleType.FOUR_WHEELER, "E1"));
        GenerateBillResponseDTO secondBill = billController.generateBill(new GenerateBillRequestDTO(second.getTokenNumber(), "X1"));
        System.out.println("  " + secondBill);
        attempt("paying Rs 100 on a Rs 60 bill", () -> paymentController.pay(new PaymentRequestDTO(secondBill.getBillId(), 100, PaymentMode.UPI)));
    }

    private static void attempt(String label, Supplier<?> action) {
        try {
            System.out.println("  " + label + " -> accepted: " + action.get());
        } catch (RuntimeException e) {
            System.out.printf("  %-36s -> %s: %s%n", label, e.getClass().getSimpleName(), e.getMessage());
        }
    }
}
