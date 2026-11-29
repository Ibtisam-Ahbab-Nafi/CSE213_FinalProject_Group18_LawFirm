package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

public class SharedDocument {

    private String documentName;
    private String caseId;
    private String documentType;
    private String sharedBy;
    private String sharedDate;
    private String filePath;

    // Constructor
    public SharedDocument(String documentName,
                          String caseId,
                          String documentType,
                          String sharedBy,
                          String sharedDate,
                          String filePath) {

        this.documentName = documentName;
        this.caseId = caseId;
        this.documentType = documentType;
        this.sharedBy = sharedBy;
        this.sharedDate = sharedDate;
        this.filePath = filePath;
    }

    // Getters and Setters
    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getCaseId() {
        return caseId;
    }

    public void setCaseId(String caseId) {
        this.caseId = caseId;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getSharedBy() {
        return sharedBy;
    }

    public void setSharedBy(String sharedBy) {
        this.sharedBy = sharedBy;
    }

    public String getSharedDate() {
        return sharedDate;
    }

    public void setSharedDate(String sharedDate) {
        this.sharedDate = sharedDate;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}