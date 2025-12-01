package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tintme_user_ban")
public class tintmeUserBan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String reason;
    
    @Enumerated(EnumType.STRING)
    private BanType banType;
    
    private LocalDateTime bannedAt;
    private LocalDateTime bannedUntil;
    private boolean active;
    
    public enum BanType {
        TIMEOUT_1H,    // 1 ora
        TIMEOUT_24H,   // 24 ore
        TIMEOUT_7D,    // 7 giorni
        PERMANENT      // Ban permanente
    }
    
    public tintmeUserBan() {
        this.bannedAt = LocalDateTime.now();
        this.active = true;
    }
    
    public tintmeUserBan(String username, String reason, BanType banType) {
        this.username = username;
        this.reason = reason;
        this.banType = banType;
        this.bannedAt = LocalDateTime.now();
        this.active = true;
        
        // Calcola bannedUntil in base al tipo di ban
        switch (banType) {
            case TIMEOUT_1H:
                this.bannedUntil = this.bannedAt.plusHours(1);
                break;
            case TIMEOUT_24H:
                this.bannedUntil = this.bannedAt.plusHours(24);
                break;
            case TIMEOUT_7D:
                this.bannedUntil = this.bannedAt.plusDays(7);
                break;
            case PERMANENT:
                this.bannedUntil = null; // Ban permanente
                break;
        }
    }
    
    public boolean isExpired() {
        if (banType == BanType.PERMANENT) {
            return false;
        }
        return bannedUntil != null && LocalDateTime.now().isAfter(bannedUntil);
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

    public BanType getBanType() {
        return banType;
    }

    public void setBanType(BanType banType) {
        this.banType = banType;
    }

    public LocalDateTime getBannedAt() {
        return bannedAt;
    }

    public void setBannedAt(LocalDateTime bannedAt) {
        this.bannedAt = bannedAt;
    }

    public LocalDateTime getBannedUntil() {
        return bannedUntil;
    }

    public void setBannedUntil(LocalDateTime bannedUntil) {
        this.bannedUntil = bannedUntil;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
