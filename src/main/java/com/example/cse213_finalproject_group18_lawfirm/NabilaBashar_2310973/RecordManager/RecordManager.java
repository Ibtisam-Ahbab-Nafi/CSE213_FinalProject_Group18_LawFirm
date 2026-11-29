package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973.RecordManager;

import java.io.Serializable;

public class RecordManager extends user implements Serializable {
    private int employeeId,
    private String department, accessLevel;

    public RecordManager(int employeeId, String department, String accessLevel) {
        this.employeeId = employeeId;
        this.department = department;
        this.accessLevel = accessLevel;
    }

    public void registerRecord() {
        System.out.println("Record register.");

    }

    public void classifyRecord() {
        System.out.println("Record should be classified.");

    }

    public void archiveRecord() {
        System.out.println(" Archived record.");

    }

    public void manageRetention() {
        System.out.println(" Retention should be managed.");

    }

    public void generateRecordsReport() {
        System.out.println("Records report should be generated.");

    }

    public LegalDocument retrieveRecord(int recordId) {
        return null;
    }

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
