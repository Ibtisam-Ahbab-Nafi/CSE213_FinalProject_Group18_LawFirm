package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.Serializable;
import java.time.LocalDate;

public class ClientAppointment implements Serializable {

    private static final long serialVersionUID = 1L;

    private String appointmentId;
    private int clientId;
    private String practiceArea;
    private String lawyer;
    private LocalDate appointmentDate;
    private String appointmentTime;
    private String method;
    private String purpose;
    private String status;

    // Default Constructor
    public ClientAppointment() {
    }

    // Parameterized Constructor
    public ClientAppointment(
            String appointmentId,
            int clientId,
            String practiceArea,
            String lawyer,
            LocalDate appointmentDate,
            String appointmentTime,
            String method,
            String purpose,
            String status) {

        this.appointmentId = appointmentId;
        this.clientId = clientId;
        this.practiceArea = practiceArea;
        this.lawyer = lawyer;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.method = method;
        this.purpose = purpose;
        this.status = status;
    }

    // Getters and Setters

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getPracticeArea() {
        return practiceArea;
    }

    public void setPracticeArea(String practiceArea) {
        this.practiceArea = practiceArea;
    }

    public String getLawyer() {
        return lawyer;
    }

    public void setLawyer(String lawyer) {
        this.lawyer = lawyer;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}