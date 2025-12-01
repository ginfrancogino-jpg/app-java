package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tintme_warning")
public class tintmeWarning {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String reason;
    private String messageContent;
    
    @Enumerated(EnumType.STRING)
    private WarningSeverity severity;
    
    private LocalDateTime timestamp;
    
    public enum WarningSeverity {
        LOW,      // Linguaggio inappropriato minore
        MEDIUM,   // Linguaggio offensivo
        HIGH,     // Odio, razzismo, discriminazione
        CRITICAL  // Minacce, violenza estrema
    }
    
    public tintmeWarning() {
        this.timestamp = LocalDateTime.now();
    }
    
    public tintmeWarning(String username, String reason, String messageContent, WarningSeverity severity) {
        this.username = username;
        this.reason = reason;
        this.messageContent = messageContent;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }

    public WarningSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(WarningSeverity severity) {
        this.severity = severity;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
