package com.scaler.LLD.Module_3.Class_7.dto.response;

import java.util.Date;

public class IssueTicketResponseDTO {
    private String tokenNumber;
    private Date entryTime;
    private String floorName;
    private String spotNumber;
    private String entryGate;

    @Override
    public String toString() {
        return "IssueTicketResponseDTO{" +
                "tokenNumber='" + tokenNumber + '\'' +
                ", entryTime=" + entryTime +
                ", floorName='" + floorName + '\'' +
                ", spotNumber='" + spotNumber + '\'' +
                ", entryGate='" + entryGate + '\'' +
                '}';
    }

    public IssueTicketResponseDTO(String tokenNumber, Date entryTime, String floorName, String spotNumber, String entryGate) {
        this.tokenNumber = tokenNumber;
        this.entryTime = entryTime;
        this.floorName = floorName;
        this.spotNumber = spotNumber;
        this.entryGate = entryGate;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public String getFloorName() {
        return floorName;
    }

    public void setFloorName(String floorName) {
        this.floorName = floorName;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    public String getEntryGate() {
        return entryGate;
    }

    public void setEntryGate(String entryGate) {
        this.entryGate = entryGate;
    }
}
