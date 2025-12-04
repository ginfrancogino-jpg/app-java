package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Challenge giornaliere di gentilezza
 */
@Entity
@Table(name = "kindness_challenges")
public class tintmeKindnessChallenge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    private String challenge;

    @Column
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Difficulty difficulty;

    @Column
    private Integer xpReward = 20;

    // Enum difficoltà
    public enum Difficulty {
        FACILE,
        MEDIA,
        DIFFICILE
    }

    // Costruttori
    public tintmeKindnessChallenge() {}

    public tintmeKindnessChallenge(String challenge, LocalDate date, Difficulty difficulty, Integer xpReward) {
        this.challenge = challenge;
        this.date = date;
        this.difficulty = difficulty;
        this.xpReward = xpReward;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChallenge() {
        return challenge;
    }

    public void setChallenge(String challenge) {
        this.challenge = challenge;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Integer getXpReward() {
        return xpReward;
    }

    public void setXpReward(Integer xpReward) {
        this.xpReward = xpReward;
    }
}
