package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "social_posts")
public class tintmeSocialPostApp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;
    
    @Column(nullable = false, length = 500)
    private String description;
    
    @Column
    private String mediaUrl; // URL immagine/video
    
    @Column
    private String musicTrack; // Traccia audio
    
    @Column
    private Integer gradient = 0; // Indice gradiente (0-4)
    
    @Column
    private LocalDateTime createdAt;
    
    @Column
    private Integer likesCount = 0;
    
    @Column
    private Integer commentsCount = 0;
    
    @Column
    private Integer sharesCount = 0;
    
    @Column
    private Integer viewsCount = 0;
    
    @ElementCollection
    @CollectionTable(name = "post_hashtags", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "hashtag")
    private Set<String> hashtags = new HashSet<>();
    
    public tintmeSocialPostApp() {
        this.createdAt = LocalDateTime.now();
        this.likesCount = 0;
        this.commentsCount = 0;
        this.sharesCount = 0;
        this.viewsCount = 0;
    }

    // Getters and Setters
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

    public String getMusicTrack() {
        return musicTrack;
    }

    public void setMusicTrack(String musicTrack) {
        this.musicTrack = musicTrack;
    }
    
    public Integer getGradient() {
        return gradient;
    }
    
    public void setGradient(Integer gradient) {
        this.gradient = gradient;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getLikesCount() {
        return likesCount;
    }

    public void setLikesCount(Integer likesCount) {
        this.likesCount = likesCount;
    }

    public Integer getCommentsCount() {
        return commentsCount;
    }

    public void setCommentsCount(Integer commentsCount) {
        this.commentsCount = commentsCount;
    }

    public Integer getSharesCount() {
        return sharesCount;
    }

    public void setSharesCount(Integer sharesCount) {
        this.sharesCount = sharesCount;
    }

    public Integer getViewsCount() {
        return viewsCount;
    }

    public void setViewsCount(Integer viewsCount) {
        this.viewsCount = viewsCount;
    }

    public Set<String> getHashtags() {
        return hashtags;
    }

    public void setHashtags(Set<String> hashtags) {
        this.hashtags = hashtags;
    }
    
    public void incrementLikes() {
        this.likesCount++;
    }
    
    public void decrementLikes() {
        if (this.likesCount > 0) {
            this.likesCount--;
        }
    }
    
    public void incrementComments() {
        this.commentsCount++;
    }
    
    public void incrementShares() {
        this.sharesCount++;
    }
    
    public void incrementViews() {
        this.viewsCount++;
    }
}
