package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.io.Serializable;

public abstract class User implements Serializable {

    private int userId;
    private String fullName;
    private String email;
    private String phone;
    private String passwordHash;

    public User(int userId, String fullName, String email, String phone, String passwordHash) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
    }

    public boolean login(String email, String password) {
        return false;
    }

    public void logout() {
        system.out.println("User logged out.");
    }

    public void updateProfile(){
        system.out.println("Profile updated.");
    }

    public Boolean changePassword(){
        return false;
    }



    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }


    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", accountStatus='" + accountStatus + '\'' +
                '}';
    }
}

