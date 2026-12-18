package com.scaler.LLD.Module_3.Class_7.homework.bill;

import com.scaler.LLD.Module_3.Class_7.model.Bill;
import com.scaler.LLD.Module_3.Class_7.model.Gate;
import com.scaler.LLD.Module_3.Class_7.model.ParkingSpot;
import com.scaler.LLD.Module_3.Class_7.model.Token;
import com.scaler.LLD.Module_3.Class_7.model.enums.BillStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateStatus;
import com.scaler.LLD.Module_3.Class_7.model.enums.GateType;
import com.scaler.LLD.Module_3.Class_7.model.enums.ParkingSpotStatus;
import com.scaler.LLD.Module_3.Class_7.repository.GateRepository;
import com.scaler.LLD.Module_3.Class_7.repository.ParkingSpotRepository;
import com.scaler.LLD.Module_3.Class_7.repository.TokenRepository;
import com.scaler.LLD.Module_3.Class_7.strategy.fee.FeeCalculationStrategy;

import java.time.Clock;
import java.util.Date;

/** Generate Bill: token + exit gate in, amount out. Frees the spot, since the car is leaving it. */
public class BillService {
    private final TokenRepository tokenRepository;
    private final GateRepository gateRepository;
    private final ParkingSpotRepository spotRepository;
    private final BillRepository billRepository;
    private final FeeCalculationStrategy feeCalculationStrategy;
    private final Clock clock;

    public BillService(TokenRepository tokenRepository, GateRepository gateRepository, ParkingSpotRepository spotRepository,
                       BillRepository billRepository, FeeCalculationStrategy feeCalculationStrategy, Clock clock) {
        this.tokenRepository = tokenRepository;
        this.gateRepository = gateRepository;
        this.spotRepository = spotRepository;
        this.billRepository = billRepository;
        this.feeCalculationStrategy = feeCalculationStrategy;
        this.clock = clock;
    }

    public Bill generateBill(GenerateBillRequestDTO request) {
        // Step 1: validate
        if (request == null || request.getTokenNumber() == null || request.getExitGateName() == null) {
            throw new IllegalArgumentException("Token number and exit gate are required");
        }
        Token token = tokenRepository.findByTokenNumber(request.getTokenNumber())
                .orElseThrow(() -> new IllegalArgumentException("Unknown token " + request.getTokenNumber()));
        Gate exitGate = gateRepository.findByGateName(request.getExitGateName())
                .orElseThrow(() -> new IllegalArgumentException("Exit Gate Doesn't Exist: " + request.getExitGateName()));
        if (exitGate.getGateType() != GateType.EXIT) {
            throw new IllegalArgumentException("Gate " + exitGate.getGateName() + " is not an exit gate");
        }
        if (exitGate.getGateStatus() != GateStatus.OPEN) {
            throw new IllegalStateException("Gate " + exitGate.getGateName() + " is " + exitGate.getGateStatus());
        }

        synchronized (token) {
            // Step 2: one bill per token -- checked and created under the token's lock
            if (billRepository.findByToken(token).isPresent()) {
                throw new IllegalStateException("Token " + token.getTokenNumber() + " already has a bill");
            }

            // Step 3: the fee, from the strategy
            Date exitTime = Date.from(clock.instant());
            int amount = feeCalculationStrategy.calculateFee(token, exitTime);

            // Step 4: free the spot
            ParkingSpot spot = token.getAssignedSpot();
            spot.setParkingSpotStatus(ParkingSpotStatus.EMPTY);
            spotRepository.save(spot);

            // Step 5: store the bill
            return billRepository.save(new Bill(token, exitTime, amount, exitGate, exitGate.getOperator(), BillStatus.GENERATED));
        }
    }
}
