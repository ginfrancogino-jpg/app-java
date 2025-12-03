package com.tintme.model;

import javax.persistence.*;

/**
 * Entità per tracciare i punteggi degli utenti nei quiz
 * Ogni risposta corretta = +1 punto
 */
@Entity
@Table(name = "quiz_scores")
public class tintmeQuizScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private tintmeUserApp user;

    @Column(nullable = false)
    private Integer correctAnswers = 0;

    @Column(nullable = false)
    private Integer totalAttempts = 0;

    @Column(nullable = false)
    private Integer totalXpEarned = 0;

    // Costruttori
    public tintmeQuizScore() {}

    public tintmeQuizScore(tintmeUserApp user) {
        this.user = user;
        this.correctAnswers = 0;
        this.totalAttempts = 0;
        this.totalXpEarned = 0;
    }

    // Metodo per aggiornare dopo una risposta
    public void recordAnswer(boolean correct, int xpEarned) {
        this.totalAttempts++;
        if (correct) {
            this.correctAnswers++;
            this.totalXpEarned += xpEarned;
        }
    }

    // Calcola percentuale di successo
    public double getSuccessRate() {
        if (totalAttempts == 0) return 0.0;
        return (correctAnswers * 100.0) / totalAttempts;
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

    public Integer getCorrectAnswers() {
        return correctAnswers;
    }

    public void setCorrectAnswers(Integer correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public Integer getTotalAttempts() {
        return totalAttempts;
    }

    public void setTotalAttempts(Integer totalAttempts) {
        this.totalAttempts = totalAttempts;
    }

    public Integer getTotalXpEarned() {
        return totalXpEarned;
    }

    public void setTotalXpEarned(Integer totalXpEarned) {
        this.totalXpEarned = totalXpEarned;
    }
}
