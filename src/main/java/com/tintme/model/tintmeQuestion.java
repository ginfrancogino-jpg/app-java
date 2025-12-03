package com.tintme.model;

import javax.persistence.*;

/**
 * Entità per domande quiz a risposta multipla
 * Supporta domande scolastiche (per ogni materia) e sociali (educazione civica)
 */
@Entity
@Table(name = "questions")
public class tintmeQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String question;

    @Column(nullable = false, length = 200)
    private String option1;

    @Column(nullable = false, length = 200)
    private String option2;

    @Column(nullable = false, length = 200)
    private String option3;

    @Column(nullable = false, length = 200)
    private String option4;

    @Column(nullable = false)
    private Integer correctAnswer; // 1, 2, 3, o 4

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionCategory category; // SCOLASTICA o SOCIALE

    @Column(length = 100)
    private String subject; // Es: "Matematica", "Storia", "Rispetto", "Convivenza Civile"

    @Column
    private Integer xpReward = 10; // XP assegnati per risposta corretta

    @Column(length = 100)
    private String difficulty; // FACILE, MEDIA, DIFFICILE

    // Costruttori
    public tintmeQuestion() {}

    public tintmeQuestion(String question, String option1, String option2, String option3, String option4,
                          Integer correctAnswer, QuestionCategory category, String subject, Integer xpReward, String difficulty) {
        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctAnswer = correctAnswer;
        this.category = category;
        this.subject = subject;
        this.xpReward = xpReward;
        this.difficulty = difficulty;
    }

    // Enum per categorie
    public enum QuestionCategory {
        SCOLASTICA, // Domande su materie scolastiche
        SOCIALE     // Domande su rispetto, convivenza, educazione civica
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOption1() {
        return option1;
    }

    public void setOption1(String option1) {
        this.option1 = option1;
    }

    public String getOption2() {
        return option2;
    }

    public void setOption2(String option2) {
        this.option2 = option2;
    }

    public String getOption3() {
        return option3;
    }

    public void setOption3(String option3) {
        this.option3 = option3;
    }

    public String getOption4() {
        return option4;
    }

    public void setOption4(String option4) {
        this.option4 = option4;
    }

    public Integer getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(Integer correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public QuestionCategory getCategory() {
        return category;
    }

    public void setCategory(QuestionCategory category) {
        this.category = category;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Integer getXpReward() {
        return xpReward;
    }

    public void setXpReward(Integer xpReward) {
        this.xpReward = xpReward;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
