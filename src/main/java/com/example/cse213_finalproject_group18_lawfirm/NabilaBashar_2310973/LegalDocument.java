package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.time.LocalDateTime;

public class LegalDocument {
    private int documentId;
    private String fileName;
    private String documentType;
    private String filePath;
    private LocalDateTime uploadedAt;
    private int version;

    public LegalDocument(int documentId, String fileName, String documentType, String filePath, LocalDateTime uploadedAt, int version) {
        this.documentId = documentId;
        this.fileName = fileName;
        this.documentType = documentType;
        this.filePath = filePath;
        this.uploadedAt = uploadedAt;
        this.version = version;
    }

    public void upload() {
        System.out.println("Document uploaded.");
    }

    public void classify() {
        System.out.println("Document classified.");
    }

    public void retrieve() {
        System.out.println("Document retrieved.");
    }

    public void updateVersion() {
        version++;
        System.out.println("Document version updated.");
    }

    public boolean checkAccess() {
        return false; // Temporary placeholder
    }

    public int getDocumentId() {
        return documentId;
    }

    public void setDocumentId(int documentId) {
        this.documentId = documentId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "LegalDocument{" +
                "documentId=" + documentId +
                ", fileName='" + fileName + '\'' +
                ", documentType='" + documentType + '\'' +
                ", filePath='" + filePath + '\'' +
                ", uploadedAt=" + uploadedAt +
                ", version=" + version +
                '}';
    }
}
