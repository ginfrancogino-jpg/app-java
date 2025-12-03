package com.tintme.repository;

import com.tintme.model.tintmeQuizScore;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface tintmeQuizScoreRepositoryApp extends JpaRepository<tintmeQuizScore, Long> {

    /**
     * Trova il punteggio di un utente
     */
    Optional<tintmeQuizScore> findByUser(tintmeUserApp user);

    /**
     * Classifica globale ordinata per risposte corrette (punti)
     */
    @Query("SELECT qs FROM tintmeQuizScore qs ORDER BY qs.correctAnswers DESC, qs.totalXpEarned DESC")
    List<tintmeQuizScore> findTopScores();

    /**
     * Top N utenti nella classifica quiz
     */
    @Query("SELECT qs FROM tintmeQuizScore qs ORDER BY qs.correctAnswers DESC, qs.totalXpEarned DESC")
    List<tintmeQuizScore> findTopN(int limit);
}
