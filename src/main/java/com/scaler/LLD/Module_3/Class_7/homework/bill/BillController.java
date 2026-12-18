package com.scaler.LLD.Module_3.Class_7.homework.bill;

import com.scaler.LLD.Module_3.Class_7.model.Bill;

import java.time.Duration;

public class BillController {
    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    public GenerateBillResponseDTO generateBill(GenerateBillRequestDTO request) {
        Bill bill = billService.generateBill(request);
        long minutes = Duration.between(bill.getToken().getEntryTime().toInstant(), bill.getExitTime().toInstant()).toMinutes();
        return new GenerateBillResponseDTO(bill.getId(), bill.getAmount(), minutes, bill.getExitGate().getGateName());
    }
}
