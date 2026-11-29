package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;
import java.time.LocalDateTime;
public class Correspondence {
    private int correspondenceId;
    private String subject;
    private String channel;
    private LocalDateTime sentAt;
    private String status;

    public Correspondence(int correspondenceId, String subject, String channel, LocalDateTime sentAt, String status) {
        this.correspondenceId = correspondenceId;
        this.subject = subject;
        this.channel = channel;
        this.sentAt = sentAt;
        this.status = status;

    }
    public void draft() {
        System.out.println("Correspondence drafted.");
    }

    public void send() {
        System.out.println("Correspondence sent.");
    }

    public void receive() {
        System.out.println("Correspondence received.");
    }

    public void logCorrespondence() {
        System.out.println("Correspondence logged.");
    }

    public int getCorrespondenceId() {
        return correspondenceId;
    }

    public void setCorrespondenceId(int correspondenceId) {
        this.correspondenceId = correspondenceId;
    }

    @Override
    public String toString() {
        return "Correspondence{" +
                "correspondenceId=" + correspondenceId +
                ", subject='" + subject + '\'' +
                ", channel='" + channel + '\'' +
                ", sentAt=" + sentAt +
                ", status='" + status + '\'' +
                '}';
    }
}
z