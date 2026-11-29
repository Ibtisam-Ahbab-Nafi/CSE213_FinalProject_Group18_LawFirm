package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.time.LocalDateTime;

public class CaseFile {
    private int fileId;
    private String caseNumber;
    private String fileTitle;
    private LocalDateTime openedAt;
    private String status;

    public CaseFile(int fileId, String caseNumber, String fileTitle, LocalDateTime openedAt, String status) {
        this.fileId = fileId;
        this.caseNumber = caseNumber;
        this.fileTitle = fileTitle;
        this.openedAt = openedAt;
        this.status = status;
    }
    public void addDocument() {
        System.out.println("Document added to case file.");
    }

    public void updateIndex() {
        System.out.println("Case file index updated.");
    }

    public void retrieveFile() {
        System.out.println("Case file retrieved.");
    }

    public void closeFile() {
        System.out.println("Case file closed.");
    }

    public int getFileId() {
        return fileId;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public String getCaseNumber() {
        return caseNumber;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getFileTitle() {
        return fileTitle;
    }

    public void setFileTitle(String fileTitle) {
        this.fileTitle = fileTitle;
    }

    public LocalDateTime getOpenedAt() {
        return openedAt;
    }

    public void setOpenedAt(LocalDateTime openedAt) {
        this.openedAt = openedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "CaseFile{" +
                "fileId=" + fileId +
                ", caseNumber='" + caseNumber + '\'' +
                ", fileTitle='" + fileTitle + '\'' +
                ", openedAt=" + openedAt +
                ", status='" + status + '\'' +
                '}';
    }
}
