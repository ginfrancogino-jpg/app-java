package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "social_likes", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"post_id", "user_id"})
})
public class tintmeSocialLikeApp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private tintmeSocialPostApp post;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;
    
    @Column
    private LocalDateTime createdAt;
    
    public tintmeSocialLikeApp() {
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public tintmeSocialPostApp getPost() {
        return post;
    }

    public void setPost(tintmeSocialPostApp post) {
        this.post = post;
    }

    public tintmeUserApp getUser() {
        return user;
    }

    public void setUser(tintmeUserApp user) {
        this.user = user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
