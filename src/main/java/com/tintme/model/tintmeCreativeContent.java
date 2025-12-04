package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * Contenuti creativi (video, musica, arte, poesia)
 */
@Entity
@Table(name = "creative_contents")
public class tintmeCreativeContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private tintmeUserApp author;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private ContentType contentType;

    @Column(length = 500)
    private String fileUrl; // URL file video/audio/immagine

    @Column(columnDefinition = "TEXT")
    private String textContent; // Testo per poesie/rap/slang

    @Column
    private LocalDateTime createdAt;

    @Column
    private Integer hearts = 0;

    @Column
    private Integer stars = 0;

    @Column
    private Integer colorReactions = 0; // Reazioni con colori

    @Column(length = 100)
    private String tags; // Tag separati da virgole

    // Enum tipo contenuto
    public enum ContentType {
        VIDEO,
        MUSICA,
        POESIA,
        RAP,
        COREOGRAFIA,
        DISEGNO,
        SLANG_WORD,
        MIXED_MEDIA
    }

    // Costruttori
    public tintmeCreativeContent() {
        this.createdAt = LocalDateTime.now();
    }

    public tintmeCreativeContent(tintmeUserApp author, String title, ContentType contentType) {
        this.author = author;
        this.title = title;
        this.contentType = contentType;
        this.createdAt = LocalDateTime.now();
        this.hearts = 0;
        this.stars = 0;
        this.colorReactions = 0;
    }

    // Metodi helper
    public void addHeart() {
        this.hearts++;
    }

    public void addStar() {
        this.stars++;
    }

    public void addColorReaction() {
        this.colorReactions++;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public tintmeUserApp getAuthor() {
        return author;
    }

    public void setAuthor(tintmeUserApp author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public void setContentType(ContentType contentType) {
        this.contentType = contentType;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getTextContent() {
        return textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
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

    public Integer getColorReactions() {
        return colorReactions;
    }

    public void setColorReactions(Integer colorReactions) {
        this.colorReactions = colorReactions;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }
}
