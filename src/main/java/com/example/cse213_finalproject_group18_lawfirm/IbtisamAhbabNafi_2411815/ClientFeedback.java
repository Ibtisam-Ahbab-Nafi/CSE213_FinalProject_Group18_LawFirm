package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ClientFeedback implements Serializable {

    private static final long serialVersionUID = 1L;

    private String feedbackId;
    private int clientId;
    private String clientName;

    private String category;
    private String subject;
    private String comments;

    private int rating;

    private LocalDateTime submittedAt;

    private String status;

    // Default Constructor
    public ClientFeedback() {
    }

    // Parameterized Constructor
    public ClientFeedback(
            String feedbackId,
            int clientId,
            String clientName,
            String category,
            String subject,
            String comments,
            int rating,
            LocalDateTime submittedAt,
            String status) {

        this.feedbackId = feedbackId;
        this.clientId = clientId;
        this.clientName = clientName;
        this.category = category;
        this.subject = subject;
        this.comments = comments;
        this.rating = rating;
        this.submittedAt = submittedAt;
        this.status = status;
    }

    public String getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Formatted date for TableView
    public String getSubmittedAtDisplay() {

        if (submittedAt == null) {
            return "";
        }

        return submittedAt.format(
                java.time.format.DateTimeFormatter.ofPattern(
                        "dd MMM yyyy, hh:mm a"
                )
        );
    }
}