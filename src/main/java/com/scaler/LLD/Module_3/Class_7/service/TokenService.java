package com.scaler.LLD.Module_3.Class_7.service;

import com.scaler.LLD.Module_3.Class_7.dto.request.IssueTicketRequestDTO;
import com.scaler.LLD.Module_3.Class_7.model.Gate;
import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.Token;
import com.scaler.LLD.Module_3.Class_7.model.Vehicle;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateType;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.repository.GateRepository;
import com.scaler.LLD.Module_3.Class_7.repository.ParkingSpotRepository;
import com.scaler.LLD.Module_3.Class_7.repository.TokenRepository;
import com.scaler.LLD.Module_3.Class_7.repository.VehicleRepository;
import com.scaler.LLD.Module_3.Class_7.strategy.slot.SlotAssignmentStrategy;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.UUID;

/**
 * The business logic of issuing a token. The rules live here, not in the controller, so every caller
 * (a gate's controller, an admin tool, a test) gets exactly the same checks.
 */
public class TokenService {
    private final GateRepository gateRepository;
    private final VehicleRepository vehicleRepository;
    private final SlotAssignmentStrategy slotAssignmentStrategy;
    private final ParkingSpotRepository spotRepository;
    private final TokenRepository tokenRepository;

    /** One lock shared by every request: finding a free spot and occupying it happen as one step. */
    private final Object spotLock = new Object();

    public TokenService(GateRepository gateRepository, VehicleRepository vehicleRepository,
                        SlotAssignmentStrategy slotAssignmentStrategy, ParkingSpotRepository spotRepository,
                        TokenRepository tokenRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.slotAssignmentStrategy = slotAssignmentStrategy;
        this.spotRepository = spotRepository;
        this.tokenRepository = tokenRepository;
    }

    public Token issueToken(IssueTicketRequestDTO request) {
        // Step 1: always validate the input first
        validate(request);
        Gate gate = gateRepository.findByGateName(request.getGateName())
                .orElseThrow(() -> new IllegalArgumentException("Entry Gate Doesn't Exist: " + request.getGateName()));
        if (gate.getGateType() != GateType.ENTRY) {
            throw new IllegalArgumentException("Gate " + gate.getGateName() + " is not an entry gate");
        }
        if (gate.getGateStatus() != GateStatus.OPEN) {
            throw new IllegalStateException("Gate " + gate.getGateName() + " is " + gate.getGateStatus());
        }

        // Step 2: slot assignment -- find and occupy under the shared lock, so two gates can't both get it
        ParkingSpot spot;
        synchronized (spotLock) {
            spot = slotAssignmentStrategy.assignSpot(spotRepository.findAll(), request.getVehicleType())
                    .orElseThrow(() -> new NoSuchElementException("No Spots Found for " + request.getVehicleType()));
            spot.setParkingSpotStatus(ParkingSpotStatus.OCCUPIED);
            spotRepository.save(spot);
        }

        // Step 3: store the vehicle -- only once it has a spot, so turned-away cars leave no rows behind
        Vehicle vehicle = vehicleRepository.save(new Vehicle(
                request.getOwnerName(),
                request.getVehicleNumber(),
                request.getVehicleType()
        ));

        // Step 4: create the token, and store it so the exit gate can find it
        Token token = new Token(
                String.valueOf(UUID.randomUUID()),
                new Date(),
                vehicle,
                spot,
                spot.getFloor(),
                gate,
                gate.getOperator()
        );
        return tokenRepository.save(token);
    }

    private static void validate(IssueTicketRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("Request is missing");
        }
        if (request.getVehicleNumber() == null || request.getVehicleNumber().isBlank()) {
            throw new IllegalArgumentException("Vehicle number is required");
        }
        if (request.getVehicleType() == null) {
            throw new IllegalArgumentException("Vehicle type is required");
        }
        if (request.getGateName() == null || request.getGateName().isBlank()) {
            throw new IllegalArgumentException("Gate name is required");
        }
    }
}
