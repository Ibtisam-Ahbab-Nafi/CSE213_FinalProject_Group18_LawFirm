package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ArchiveRecord {


    private int archiveId;
    private LocalDateTime archivedAt;
    private LocalDate retentionUntil;
    private String archiveLocation;

    public ArchiveRecord(int archiveId, LocalDateTime archivedAt, LocalDate retentionUntil, String archiveLocation) {
        this.archiveId = archiveId;
        this.archivedAt = archivedAt;
        this.retentionUntil = retentionUntil;
        this.archiveLocation = archiveLocation;
      }

    public void archive() {
        System.out.println("Record archived.");
    }

    public void restore() {
        System.out.println("Record restored.");
    }

    public void disposeAfterRetention() {
        System.out.println("Record disposed after retention.");
    }

    public void trackArchive() {
        System.out.println("Archive tracked.");
    }


    public int getArchiveId() {
        return archiveId;
    }

    public void setArchiveId(int archiveId) {
        this.archiveId = archiveId;
    }

    public LocalDateTime getArchivedAt() {
        return archivedAt;
    }

    public void setArchivedAt(LocalDateTime archivedAt) {
        this.archivedAt = archivedAt;
    }

    public LocalDate getRetentionUntil() {
        return retentionUntil;
    }

    public void setRetentionUntil(LocalDate retentionUntil) {
        this.retentionUntil = retentionUntil;
    }

    public String getArchiveLocation() {
        return archiveLocation;
    }

    public void setArchiveLocation(String archiveLocation) {
        this.archiveLocation = archiveLocation;
    }

    @Override
    public String toString() {
        return "ArchiveRecord{" +
                "archiveId=" + archiveId +
                ", archivedAt=" + archivedAt +
                ", retentionUntil=" + retentionUntil +
                ", archiveLocation='" + archiveLocation + '\'' +
                '}';
    }
}

