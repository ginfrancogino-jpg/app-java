package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Post sulla bacheca True Colors - espressione autentica
 */
@Entity
@Table(name = "true_colors_posts")
public class tintmeTrueColorsPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private tintmeUserApp author;

    @Column(length = 200)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private PostType type;

    @Column(length = 7)
    private String dominantColor;

    @ElementCollection
    @CollectionTable(name = "true_colors_tags", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "tag")
    private Set<String> tags = new HashSet<>();

    @Column
    private String mediaUrl;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column
    private Integer heartReactions = 0;

    @Column
    private Integer starReactions = 0;

    @Column
    private Integer rainbowReactions = 0;

    @Column
    private Boolean isAuthentic = true; // per filtrare contenuti autentici

    public enum PostType {
        PENSIERO_PROFONDO,
        OPERA_ARTISTICA,
        MUSICA_ORIGINALE,
        POESIA,
        FOTOGRAFIA,
        VIDEO_ESPRESSIVO,
        RIFLESSIONE,
        DOMANDA_AUTENTICA
    }

    // Costruttori
    public tintmeTrueColorsPost() {
        this.createdAt = LocalDateTime.now();
    }

    public tintmeTrueColorsPost(tintmeUserApp author, String content, PostType type) {
        this();
        this.author = author;
        this.content = content;
        this.type = type;
    }

    // Metodi helper
    public void addHeartReaction() {
        this.heartReactions++;
    }

    public void addStarReaction() {
        this.starReactions++;
    }

    public void addRainbowReaction() {
        this.rainbowReactions++;
    }

    public void addTag(String tag) {
        this.tags.add(tag.toLowerCase());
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public PostType getType() {
        return type;
    }

    public void setType(PostType type) {
        this.type = type;
    }

    public String getDominantColor() {
        return dominantColor;
    }

    public void setDominantColor(String dominantColor) {
        this.dominantColor = dominantColor;
    }

    public Set<String> getTags() {
        return tags;
    }

    public void setTags(Set<String> tags) {
        this.tags = tags;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getHeartReactions() {
        return heartReactions;
    }

    public void setHeartReactions(Integer heartReactions) {
        this.heartReactions = heartReactions;
    }

    public Integer getStarReactions() {
        return starReactions;
    }

    public void setStarReactions(Integer starReactions) {
        this.starReactions = starReactions;
    }

    public Integer getRainbowReactions() {
        return rainbowReactions;
    }

    public void setRainbowReactions(Integer rainbowReactions) {
        this.rainbowReactions = rainbowReactions;
    }

    public Boolean getIsAuthentic() {
        return isAuthentic;
    }

    public void setIsAuthentic(Boolean isAuthentic) {
        this.isAuthentic = isAuthentic;
    }
}
