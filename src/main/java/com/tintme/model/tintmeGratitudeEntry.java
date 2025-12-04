package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Diario di gratitudine quotidiano
 */
@Entity
@Table(name = "gratitude_entries")
public class tintmeGratitudeEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false, length = 500)
    private String gratitudeText;

    @Column(length = 7)
    private String colorMood; // Colore dell'emozione

    @Column
    private Boolean isPrivate = true;

    // Costruttori
    public tintmeGratitudeEntry() {}

    public tintmeGratitudeEntry(tintmeUserApp user, String gratitudeText) {
        this.user = user;
        this.gratitudeText = gratitudeText;
        this.date = LocalDate.now();
        this.isPrivate = true;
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

    public String getGratitudeText() {
        return gratitudeText;
    }

    public void setGratitudeText(String gratitudeText) {
        this.gratitudeText = gratitudeText;
    }

    public String getColorMood() {
        return colorMood;
    }

    public void setColorMood(String colorMood) {
        this.colorMood = colorMood;
    }

    public Boolean getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(Boolean isPrivate) {
        this.isPrivate = isPrivate;
    }
}
