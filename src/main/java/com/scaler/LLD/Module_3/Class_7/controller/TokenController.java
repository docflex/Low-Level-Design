package com.scaler.LLD.Module_3.Class_7.controller;

import com.scaler.LLD.Module_3.Class_7.dto.request.IssueTicketRequestDTO;
import com.scaler.LLD.Module_3.Class_7.dto.response.IssueTicketResponseDTO;
import com.scaler.LLD.Module_3.Class_7.model.Token;
import com.scaler.LLD.Module_3.Class_7.service.TokenService;

public class TokenController {
    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    public IssueTicketResponseDTO issueToken(IssueTicketRequestDTO request) {
        Token token = tokenService.issueToken(request);

        return new IssueTicketResponseDTO(
                token.getTokenNumber(),
                token.getEntryTime(),
                token.getParkingFloor().getFloorName(),
                token.getAssignedSpot().getSpotNumber(),
                token.getEntryGate().getGateName()
        );
    }
}
