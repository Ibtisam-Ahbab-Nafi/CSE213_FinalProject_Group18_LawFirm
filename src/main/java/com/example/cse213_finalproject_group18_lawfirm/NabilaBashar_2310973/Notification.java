package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.time.LocalDateTime;

public class Notification {
    private int notificationId;
    private String message;
    private String channel;
    private LocalDateTime createdAt;
    private boolean isRead;

    public Notification(int notificationId, String message, String channel, LocalDateTime createdAt, boolean isRead) {
        this.notificationId = notificationId;
        this.message = message;
        this.channel = channel;
        this.createdAt = createdAt;
        this.isRead = isRead;


    }

    public void send() {
        System.out.println("Notification sent.");
    }

    public void markAsRead() {
        isRead = true;
        System.out.println("Notification marked as read.");
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "notificationId=" + notificationId +
                ", message='" + message + '\'' +
                ", channel='" + channel + '\'' +
                ", createdAt=" + createdAt +
                ", isRead=" + isRead +
                '}';
    }
}
