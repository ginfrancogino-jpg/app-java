package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tintme_chat_report")
public class tintmeChatReport {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String reporterUsername;
    private String reportedChatId;
    private String reportedUser;
    private String reason;
    
    @Enumerated(EnumType.STRING)
    private ReportStatus status;
    
    @Enumerated(EnumType.STRING)
    private ReportType reportType;
    
    private LocalDateTime reportedAt;
    private LocalDateTime reviewedAt;
    private String reviewNotes;
    
    public enum ReportStatus {
        PENDING,    // In attesa di revisione
        REVIEWING,  // In revisione dal bot
        RESOLVED,   // Risolto
        DISMISSED   // Respinto
    }
    
    public enum ReportType {
        HARASSMENT,         // Molestie
        HATE_SPEECH,        // Discorsi d'odio
        SPAM,              // Spam
        INAPPROPRIATE,     // Contenuto inappropriato
        THREATS,           // Minacce
        OTHER              // Altro
    }
    
    public tintmeChatReport() {
        this.reportedAt = LocalDateTime.now();
        this.status = ReportStatus.PENDING;
    }
    
    public tintmeChatReport(String reporterUsername, String reportedChatId, 
                           String reportedUser, String reason, ReportType reportType) {
        this.reporterUsername = reporterUsername;
        this.reportedChatId = reportedChatId;
        this.reportedUser = reportedUser;
        this.reason = reason;
        this.reportType = reportType;
        this.reportedAt = LocalDateTime.now();
        this.status = ReportStatus.PENDING;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReporterUsername() {
        return reporterUsername;
    }

    public void setReporterUsername(String reporterUsername) {
        this.reporterUsername = reporterUsername;
    }

    public String getReportedChatId() {
        return reportedChatId;
    }

    public void setReportedChatId(String reportedChatId) {
        this.reportedChatId = reportedChatId;
    }

    public String getReportedUser() {
        return reportedUser;
    }

    public void setReportedUser(String reportedUser) {
        this.reportedUser = reportedUser;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public ReportStatus getStatus() {
        return status;
    }

    public void setStatus(ReportStatus status) {
        this.status = status;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(LocalDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public String getReviewNotes() {
        return reviewNotes;
    }

    public void setReviewNotes(String reviewNotes) {
        this.reviewNotes = reviewNotes;
    }
}
