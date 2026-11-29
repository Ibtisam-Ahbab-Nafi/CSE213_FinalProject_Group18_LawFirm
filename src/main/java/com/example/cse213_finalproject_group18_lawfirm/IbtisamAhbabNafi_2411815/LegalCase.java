package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.util.List;

public class LegalCase {

    // Attributes
    private String caseId;
    private String clientId;
    private String practiceArea;
    private String caseTitle;
    private String status;
    private String assignedLawyer;

    private List<String> timeline;
    private List<String> hearings;
    private List<String> updates;


    // Constructor
    public LegalCase(String caseId, String clientId,
                     String practiceArea, String caseTitle,
                     String status, String assignedLawyer,
                     List<String> timeline,
                     List<String> hearings,
                     List<String> updates) {

        this.caseId = caseId;
        this.clientId = clientId;
        this.practiceArea = practiceArea;
        this.caseTitle = caseTitle;
        this.status = status;
        this.assignedLawyer = assignedLawyer;
        this.timeline = timeline;
        this.hearings = hearings;
        this.updates = updates;
    }


    // Getters and Setters
    public String getCaseId() {
        return caseId;
    }

    public void setCaseId(String caseId) {
        this.caseId = caseId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getPracticeArea() {
        return practiceArea;
    }

    public void setPracticeArea(String practiceArea) {
        this.practiceArea = practiceArea;
    }

    public String getCaseTitle() {
        return caseTitle;
    }

    public void setCaseTitle(String caseTitle) {
        this.caseTitle = caseTitle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAssignedLawyer() {
        return assignedLawyer;
    }

    public void setAssignedLawyer(String assignedLawyer) {
        this.assignedLawyer = assignedLawyer;
    }

    public List<String> getTimeline() {
        return timeline;
    }

    public void setTimeline(List<String> timeline) {
        this.timeline = timeline;
    }

    public List<String> getHearings() {
        return hearings;
    }

    public void setHearings(List<String> hearings) {
        this.hearings = hearings;
    }

    public List<String> getUpdates() {
        return updates;
    }

    public void setUpdates(List<String> updates) {
        this.updates = updates;
    }

}