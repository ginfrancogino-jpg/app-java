package com.tintme.repository;

import com.tintme.model.tintmePrivateDiaryEntry;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface tintmePrivateDiaryRepositoryApp extends JpaRepository<tintmePrivateDiaryEntry, Long> {
    
    List<tintmePrivateDiaryEntry> findByUserOrderByDateDesc(tintmeUserApp user);
    
    Optional<tintmePrivateDiaryEntry> findByUserAndDate(tintmeUserApp user, LocalDate date);
    
    List<tintmePrivateDiaryEntry> findByUserAndMood(tintmeUserApp user, tintmePrivateDiaryEntry mood);
}
