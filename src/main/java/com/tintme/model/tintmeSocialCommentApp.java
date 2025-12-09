package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "social_comments")
public class tintmeSocialCommentApp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private tintmeSocialPostApp post;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;
    
    @Column(nullable = false, length = 300)
    private String text;
    
    @Column
    private LocalDateTime createdAt;
    
    public tintmeSocialCommentApp() {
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

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
