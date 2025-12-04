package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * Profilo cromatico e personalità dell'utente
 */
@Entity
@Table(name = "user_profiles")
public class tintmeUserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private tintmeUserApp user;

    @Column(length = 7)
    private String currentColor = "#667eea"; // Colore attuale (hex)

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Mood currentMood = Mood.NEUTRO;

    @Column(length = 500)
    private String moodNote; // Nota sul mood corrente

    @Column(columnDefinition = "TEXT")
    private String drawingData; // Dati canvas del disegno libero (JSON/Base64)

    @Column(length = 1000)
    private String personalValues; // Valori importanti per l'utente

    @Column
    private LocalDateTime lastColorChange;

    @Column
    private LocalDateTime lastMoodChange;

    // Costruttori
    public tintmeUserProfile() {}

    public tintmeUserProfile(tintmeUserApp user) {
        this.user = user;
        this.currentColor = "#667eea";
        this.currentMood = Mood.NEUTRO;
        this.lastColorChange = LocalDateTime.now();
        this.lastMoodChange = LocalDateTime.now();
    }

    // Enum Mood (emozioni)
    public enum Mood {
        GIOIA("#FFD700"),           // Oro
        TRISTEZZA("#4682B4"),       // Blu acciaio
        PAURA("#8B008B"),           // Viola scuro
        RABBIA("#DC143C"),          // Rosso cremisi
        SOGNO("#87CEEB"),           // Celeste
        FRAGILITA("#FFB6C1"),       // Rosa chiaro
        SPERANZA("#32CD32"),        // Verde lime
        CALMA("#98FB98"),           // Verde pallido
        ENERGIA("#FF6347"),         // Pomodoro
        NEUTRO("#808080");          // Grigio

        private final String defaultColor;

        Mood(String defaultColor) {
            this.defaultColor = defaultColor;
        }

        public String getDefaultColor() {
            return defaultColor;
        }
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

    public String getCurrentColor() {
        return currentColor;
    }

    public void setCurrentColor(String currentColor) {
        this.currentColor = currentColor;
        this.lastColorChange = LocalDateTime.now();
    }

    public Mood getCurrentMood() {
        return currentMood;
    }

    public void setCurrentMood(Mood currentMood) {
        this.currentMood = currentMood;
        this.lastMoodChange = LocalDateTime.now();
    }

    public String getMoodNote() {
        return moodNote;
    }

    public void setMoodNote(String moodNote) {
        this.moodNote = moodNote;
    }

    public String getDrawingData() {
        return drawingData;
    }

    public void setDrawingData(String drawingData) {
        this.drawingData = drawingData;
    }

    public String getPersonalValues() {
        return personalValues;
    }

    public void setPersonalValues(String personalValues) {
        this.personalValues = personalValues;
    }

    public LocalDateTime getLastColorChange() {
        return lastColorChange;
    }

    public void setLastColorChange(LocalDateTime lastColorChange) {
        this.lastColorChange = lastColorChange;
    }

    public LocalDateTime getLastMoodChange() {
        return lastMoodChange;
    }

    public void setLastMoodChange(LocalDateTime lastMoodChange) {
        this.lastMoodChange = lastMoodChange;
    }
}
