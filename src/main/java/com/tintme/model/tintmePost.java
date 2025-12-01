package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posts")
public class tintmePost {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    @Column
    private String mediaPath; // Immagine o video
    
    @Column
    private String mediaType; // IMAGE, VIDEO
    
    @Column
    private LocalDateTime createdAt;
    
    @Column
    private Integer likes = 0;
    
    @ElementCollection
    @CollectionTable(name = "post_likes", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "username")
    private List<String> likedBy = new ArrayList<>();
    
    @ElementCollection
    @CollectionTable(name = "post_comments", joinColumns = @JoinColumn(name = "post_id"))
    private List<String> comments = new ArrayList<>();
    
    public tintmePost() {
        this.createdAt = LocalDateTime.now();
    }
    
    public tintmePost(tintmeUserApp user, String content) {
        this.user = user;
        this.content = content;
        this.createdAt = LocalDateTime.now();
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
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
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
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public Integer getLikes() {
        return likes;
    }
    
    public void setLikes(Integer likes) {
        this.likes = likes;
    }
    
    public List<String> getLikedBy() {
        return likedBy;
    }
    
    public void setLikedBy(List<String> likedBy) {
        this.likedBy = likedBy;
    }
    
    public List<String> getComments() {
        return comments;
    }
    
    public void setComments(List<String> comments) {
        this.comments = comments;
    }
    
    public void addLike(String username) {
        if (!likedBy.contains(username)) {
            likedBy.add(username);
            likes++;
        }
    }
    
    public void removeLike(String username) {
        if (likedBy.remove(username)) {
            likes--;
        }
    }
    
    public void addComment(String comment) {
        comments.add(comment);
    }
}
