package com.scaler.Splitwise.controller;

import com.scaler.Splitwise.dto.request.GroupSettleUpRequestDTO;
import com.scaler.Splitwise.dto.request.UserSettleUpRequestDTO;
import com.scaler.Splitwise.dto.response.SettleUpResponseDTO;
import com.scaler.Splitwise.model.Expense;
import com.scaler.Splitwise.service.SettleUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class SettleUpController {

    private final SettleUpService settleUpService;

    public SettleUpResponseDTO groupSettleUp(GroupSettleUpRequestDTO request) {
        SettleUpResponseDTO response = new SettleUpResponseDTO();
        List<Expense> settlements = settleUpService
                .getGroupSettlementTransactions(
                        request.getGroupId(), request.getStrategy());
        response.setSettlements(settlements);
        return response;
    }

    public SettleUpResponseDTO userSettleUp(UserSettleUpRequestDTO request) {
        SettleUpResponseDTO response = new SettleUpResponseDTO();
        List<Expense> settlements = settleUpService
                .getUserSettlementTransactions(
                        request.getUserId(), request.getStrategy());
        response.setSettlements(settlements);
        return response;
    }
}
