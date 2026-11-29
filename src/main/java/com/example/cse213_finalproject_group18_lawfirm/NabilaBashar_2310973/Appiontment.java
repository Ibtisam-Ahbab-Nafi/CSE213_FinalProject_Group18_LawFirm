package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.time.LocalDateTime;

public class Appiontment {
    private int appointmentId;
    private LocalDateTime dateTime;
    private String purpose;
    private String status;

    public Appiontment(int appointmentId, LocalDateTime dateTime, String purpose, String status) {
        this.appointmentId = appointmentId;
        this.dateTime = dateTime;
        this.purpose = purpose;
        this.status = status;
    }
    public void schedule() {
        System.out.println("Appointment scheduled.");
    }

    public void reschedule() {
        System.out.println("Appointment rescheduled.");
    }

    public void cancel() {
        System.out.println("Appointment cancelled.");
    }

    public void confirm() {
        System.out.println("Appointment confirmed.");
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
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

    @Override
    public String toString() {
        return "Appiontment{" +
                "appointmentId=" + appointmentId +
                ", dateTime=" + dateTime +
                ", purpose='" + purpose + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
