package com.scaler.LLD.Module_3.Class_7.homework.bill;

/** What the driver hands over at the exit: the token number printed on the ticket, at an exit gate. */
public class GenerateBillRequestDTO {
    private final String tokenNumber;
    private final String exitGateName;

    public GenerateBillRequestDTO(String tokenNumber, String exitGateName) {
        this.tokenNumber = tokenNumber;
        this.exitGateName = exitGateName;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public String getExitGateName() {
        return exitGateName;
    }
}
