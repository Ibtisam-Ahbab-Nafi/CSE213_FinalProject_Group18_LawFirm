package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.Serializable;
import java.time.LocalDateTime;

public class ClientMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    private String messageId;
    private int clientId;
    private String sender;
    private String content;
    private LocalDateTime sentAt;
    private boolean fromClient;

    public ClientMessage() {
    }

    public ClientMessage(
            String messageId,
            int clientId,
            String sender,
            String content,
            LocalDateTime sentAt,
            boolean fromClient) {

        this.messageId = messageId;
        this.clientId = clientId;
        this.sender = sender;
        this.content = content;
        this.sentAt = sentAt;
        this.fromClient = fromClient;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }

    public boolean isFromClient() {
        return fromClient;
    }

    public void setFromClient(boolean fromClient) {
        this.fromClient = fromClient;
    }
}