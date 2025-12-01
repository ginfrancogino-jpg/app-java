package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stories")
public class tintmeStory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;
    
    @Column(nullable = false)
    private String mediaPath; // Immagine o video
    
    @Column
    private String mediaType; // IMAGE, VIDEO
    
    @Column
    private String caption;
    
    @Column
    private LocalDateTime createdAt;
    
    @Column
    private LocalDateTime expiresAt; // Scadenza dopo 24 ore
    
    @Column
    private Integer views = 0;
    
    public tintmeStory() {
        this.createdAt = LocalDateTime.now();
        this.expiresAt = LocalDateTime.now().plusHours(24);
    }
    
    public tintmeStory(tintmeUserApp user, String mediaPath, String mediaType) {
        this.user = user;
        this.mediaPath = mediaPath;
        this.mediaType = mediaType;
        this.createdAt = LocalDateTime.now();
        this.expiresAt = LocalDateTime.now().plusHours(24);
    }
    
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }
    
    // Getters e Setters
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public tintmeUserApp getUser() {
        return user;
    }
    
    public void setUser(tintmeUserApp user) {
        this.user = user;
    }
    
    public String getMediaPath() {
        return mediaPath;
    }
    
    public void setMediaPath(String mediaPath) {
        this.mediaPath = mediaPath;
    }
    
    public String getMediaType() {
        return mediaType;
    }
    
    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }
    
    public String getCaption() {
        return caption;
    }
    
    public void setCaption(String caption) {
        this.caption = caption;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
    
    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
    
    public Integer getViews() {
        return views;
    }
    
    public void setViews(Integer views) {
        this.views = views;
    }
    
    public void incrementViews() {
        this.views++;
    }
}
