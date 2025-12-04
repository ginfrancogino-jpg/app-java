package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * Messaggi anonimi di gentilezza (Wall of Kindness)
 */
@Entity
@Table(name = "kindness_messages")
public class tintmeKindnessMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String message;

    @Column
    private Boolean isAnonymous = true;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private tintmeUserApp author; // Null se anonimo

    @Column
    private LocalDateTime createdAt;

    @Column
    private Integer hearts = 0; // Reazioni con cuori

    @Column
    private Integer stars = 0; // Reazioni con stelle

    @Column(length = 7)
    private String colorTag; // Colore associato al messaggio

    // Costruttori
    public tintmeKindnessMessage() {
        this.createdAt = LocalDateTime.now();
    }

    public tintmeKindnessMessage(String message, Boolean isAnonymous, tintmeUserApp author) {
        this.message = message;
        this.isAnonymous = isAnonymous;
        this.author = isAnonymous ? null : author;
        this.createdAt = LocalDateTime.now();
        this.hearts = 0;
        this.stars = 0;
    }

    // Metodi helper
    public void addHeart() {
        this.hearts++;
    }

    public void addStar() {
        this.stars++;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Boolean getIsAnonymous() {
        return isAnonymous;
    }

    public void setIsAnonymous(Boolean anonymous) {
        isAnonymous = anonymous;
    }

    public tintmeUserApp getAuthor() {
        return author;
    }

    public void setAuthor(tintmeUserApp author) {
        this.author = author;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getHearts() {
        return hearts;
    }

    public void setHearts(Integer hearts) {
        this.hearts = hearts;
    }

    public Integer getStars() {
        return stars;
    }

    public void setStars(Integer stars) {
        this.stars = stars;
    }

    public String getColorTag() {
        return colorTag;
    }

    public void setColorTag(String colorTag) {
        this.colorTag = colorTag;
    }
}
