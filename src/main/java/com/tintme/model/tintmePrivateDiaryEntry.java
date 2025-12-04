package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Diario personale privato protetto
 */
@Entity
@Table(name = "private_diary")
public class tintmePrivateDiaryEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;

    @Column(nullable = false)
    private LocalDate date;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(length = 7)
    private String moodColor;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private tintmeUserProfile.Mood mood;

    @Column(length = 100)
    private String title;

    // Costruttori
    public tintmePrivateDiaryEntry() {}

    public tintmePrivateDiaryEntry(tintmeUserApp user, String content, String title) {
        this.user = user;
        this.content = content;
        this.title = title;
        this.date = LocalDate.now();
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getMoodColor() {
        return moodColor;
    }

    public void setMoodColor(String moodColor) {
        this.moodColor = moodColor;
    }

    public tintmeUserProfile.Mood getMood() {
        return mood;
    }

    public void setMood(tintmeUserProfile.Mood mood) {
        this.mood = mood;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
