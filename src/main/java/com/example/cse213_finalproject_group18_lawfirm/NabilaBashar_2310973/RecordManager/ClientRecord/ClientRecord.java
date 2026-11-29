package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.RecordManager.ClientRecord;

import java.time.LocalDateTime;

public class ClientRecord {
    private int recordId;
    private int clientId;
    private LocalDateTime createdAt;
    private String recordStatus;

    public ClientRecord(int recordId, int clientId, LocalDateTime createdAt, String recordStatus) {
        this.recordId = recordId;
        this.clientId = clientId;
        this.createdAt = createdAt;
        this.recordStatus = recordStatus;
    }
    public void createRecord() {
        System.out.println("Client record created.");
    }

    public void updateRecord() {
        System.out.println("Client record updated.");
    }

    public boolean verifyRecord() {
        return false; // Temporary placeholder
    }

    public void retrieveRecord() {
        System.out.println("Client record retrieved.");
    }


    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getRecordStatus() {
        return recordStatus;
    }

    public void setRecordStatus(String recordStatus) {
        this.recordStatus = recordStatus;
    }

    @Override
    public String toString() {
        return "ClientRecord{" +
                "recordId=" + recordId +
                ", clientId=" + clientId +
                ", createdAt=" + createdAt +
                ", recordStatus='" + recordStatus + '\'' +
                '}';
    }
}
