package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.RecordManager;

import java.io.Serializable;

import com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.User;

import com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.LegalDocument;

public class RecordManager extends User implements Serializable {

    private int employeeId;
    private String department;
    private String accessLevel;

    // Constructor
    public RecordManager(int employeeId,
                         String department,
                         String accessLevel) {

        super();

        this.employeeId = employeeId;
        this.department = department;
        this.accessLevel = accessLevel;
    }

    public void registerRecord() {
        System.out.println("Record registered.");
    }

    public void classifyRecord() {
        System.out.println("Record classified.");
    }

    public void archiveRecord() {
        System.out.println("Record archived.");
    }

    public void manageRetention() {
        System.out.println("Retention managed.");
    }

    public void generateRecordsReport() {
        System.out.println("Records report generated.");
    }

    public LegalDocument retrieveRecord(int recordId) {
        return null;
    }

    // Getters and Setters

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }

    @Override
    public String toString() {
        return "RecordManager{" +
                "employeeId=" + employeeId +
                ", department='" + department + '\'' +
                ", accessLevel='" + accessLevel + '\'' +
                '}';
    }
}