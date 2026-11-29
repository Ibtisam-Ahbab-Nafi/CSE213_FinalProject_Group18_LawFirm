package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.LegalSecretary;

import java.io.Serializable;

import com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.User;

public class LegalSecretary extends User implements Serializable {
    private int employeeId,assignedLawyerId;
    private String OfficeExtension;

    public LegalSecretary(int employeeId, int assignedLawyerId, String officeExtension) {
        super();
        this.employeeId = employeeId;
        this.assignedLawyerId = assignedLawyerId;
        OfficeExtension = officeExtension;
    }


    public void rescheduleAppointment() {
        System.out.println("Rescheduling appointment.");
    }

    public void scheduleAppointment(){
        System.out.println("Scheduling appointment.");

    }

    public void sendReminder() {
        System.out.println("Sending reminder.");
    }

    public void prepareCorrespondence() {
        System.out.println("Preparing correspondence.");
    }

    public void updateClientContact() {
        System.out.println("Updating client contact.");
    }

    public void coordinateTask() {
        System.out.println("Coordinating task.");
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getAssignedLawyerId() {
        return assignedLawyerId;
    }

    public void setAssignedLawyerId(int assignedLawyerId) {
        this.assignedLawyerId = assignedLawyerId;
    }

    public String getOfficeExtension() {
        return OfficeExtension;
    }

    public void setOfficeExtension(String officeExtension) {
        OfficeExtension = officeExtension;
    }

    @Override
    public String toString() {
        return "LegalSecretary{" +
                "employeeId=" + employeeId +
                ", assignedLawyerId=" + assignedLawyerId +
                ", OfficeExtension='" + OfficeExtension + '\'' +
                '}';
    }

}
