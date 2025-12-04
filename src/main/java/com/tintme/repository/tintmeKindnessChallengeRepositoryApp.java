package com.tintme.repository;

import com.tintme.model.tintmeKindnessChallenge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface tintmeKindnessChallengeRepositoryApp extends JpaRepository<tintmeKindnessChallenge, Long> {
    
    Optional<tintmeKindnessChallenge> findByDate(LocalDate date);
    
    List<tintmeKindnessChallenge> findByDifficulty(tintmeKindnessChallenge.Difficulty difficulty);
    
    List<tintmeKindnessChallenge> findByOrderByDateDesc();
}
