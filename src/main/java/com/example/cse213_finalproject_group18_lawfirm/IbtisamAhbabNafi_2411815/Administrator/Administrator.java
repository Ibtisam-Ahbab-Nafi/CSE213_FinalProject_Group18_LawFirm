package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.Administrator;

public class Administrator {

    private int administratorId;
    private String fullName;
    private String email;

    public Administrator(int administratorId, String fullName, String email) {
        this.administratorId = administratorId;
        this.fullName = fullName;
        this.email = email;
    }

    public int getAdministratorId() {
        return administratorId;
    }

    public void setAdministratorId(int administratorId) {
        this.administratorId = administratorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
