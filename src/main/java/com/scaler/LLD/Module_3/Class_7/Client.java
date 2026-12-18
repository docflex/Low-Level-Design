package com.scaler.LLD.Module_3.Class_7;

import com.scaler.LLD.Module_3.Class_7.controller.TokenController;
import com.scaler.LLD.Module_3.Class_7.dto.request.IssueTicketRequestDTO;
import com.scaler.LLD.Module_3.Class_7.dto.response.IssueTicketResponseDTO;
import com.scaler.LLD.Module_3.Class_7.model.Floor;
import com.scaler.LLD.Module_3.Class_7.model.Gate;
import com.scaler.LLD.Module_3.Class_7.model.Operator;
import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateType;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.VehicleType;
import com.scaler.LLD.Module_3.Class_7.repository.GateRepository;
import com.scaler.LLD.Module_3.Class_7.repository.ParkingSpotRepository;
import com.scaler.LLD.Module_3.Class_7.repository.TokenRepository;
import com.scaler.LLD.Module_3.Class_7.repository.VehicleRepository;
import com.scaler.LLD.Module_3.Class_7.service.TokenService;
import com.scaler.LLD.Module_3.Class_7.strategy.slot.NearestSpotStrategy;
import com.scaler.LLD.Module_3.Class_7.strategy.slot.SlotAssignmentStrategy;

import java.util.Date;
import java.util.List;

/**
 * Issuing tokens through the controller, as a gate's terminal would: two cars get the two spots,
 * a third is turned away, and bad requests are refused by the checks in the service.
 */
public class Client {
    public static void main(String[] args) {
        GateRepository gateRepository = new GateRepository();
        VehicleRepository vehicleRepository = new VehicleRepository();
        SlotAssignmentStrategy slotAssignmentStrategy = new NearestSpotStrategy();
        ParkingSpotRepository spotRepository = new ParkingSpotRepository();
        TokenRepository tokenRepository = new TokenRepository();

        TokenService tokenService = new TokenService(
                gateRepository,
                vehicleRepository,
                slotAssignmentStrategy,
                spotRepository,
                tokenRepository
        );

        TokenController controller = new TokenController(tokenService);

        Operator rehber = new Operator("Rehber", "rehber@parking.in", new Date(), new Date());
        gateRepository.save(new Gate("E1", GateType.ENTRY, rehber, GateStatus.OPEN));
        gateRepository.save(new Gate("X1", GateType.EXIT, rehber, GateStatus.OPEN));

        Floor floor = new Floor();
        floor.setFloorName("Ground");
        ParkingSpot parkingSpot1 = new ParkingSpot("A1", VehicleType.FOUR_WHEELER, ParkingSpotStatus.EMPTY, floor);
        ParkingSpot parkingSpot2 = new ParkingSpot("A2", VehicleType.FOUR_WHEELER, ParkingSpotStatus.EMPTY, floor);
        floor.setSpots(List.of(parkingSpot1, parkingSpot2));
        spotRepository.save(parkingSpot1);
        spotRepository.save(parkingSpot2);

        System.out.println("=== 1. Two cars at entry gate E1 ===");
        print(controller.issueToken(new IssueTicketRequestDTO("Abhishek", "HR225A1234", VehicleType.FOUR_WHEELER, "E1")));
        print(controller.issueToken(new IssueTicketRequestDTO("Varun", "WB012J1234", VehicleType.FOUR_WHEELER, "E1")));

        System.out.println("\n=== 2. What the service refuses ===");
        attempt(controller, "a third car: both spots taken",
                new IssueTicketRequestDTO("Meera", "KA01AB1234", VehicleType.FOUR_WHEELER, "E1"));
        attempt(controller, "a car at X1, an exit gate",
                new IssueTicketRequestDTO("Meera", "KA01AB1234", VehicleType.FOUR_WHEELER, "X1"));
        attempt(controller, "a gate that doesn't exist",
                new IssueTicketRequestDTO("Meera", "KA01AB1234", VehicleType.FOUR_WHEELER, "E9"));
        attempt(controller, "no vehicle number",
                new IssueTicketRequestDTO("Meera", " ", VehicleType.FOUR_WHEELER, "E1"));

        System.out.println("\n=== 3. What was stored ===");
        System.out.println("  tokens:   " + tokenRepository.findAll().size() + " (ids "
                + tokenRepository.findAll().stream().map(t -> String.valueOf(t.getId())).toList() + ")");
        System.out.println("  vehicles: " + vehicleRepository.findAll().size()
                + " (the refused cars left no vehicle rows behind)");
        for (ParkingSpot spot : spotRepository.findAll()) {
            System.out.println("  spot:     " + spot);
        }
    }

    private static void print(IssueTicketResponseDTO response) {
        System.out.println("  " + response.getSpotNumber() + " on " + response.getFloorName() + " via gate "
                + response.getEntryGate() + ", token " + response.getTokenNumber().substring(0, 8) + "...");
    }

    private static void attempt(TokenController controller, String label, IssueTicketRequestDTO request) {
        try {
            print(controller.issueToken(request));
        } catch (RuntimeException e) {
            System.out.printf("  %-30s -> %s: %s%n", label, e.getClass().getSimpleName(), e.getMessage());
        }
    }
}
