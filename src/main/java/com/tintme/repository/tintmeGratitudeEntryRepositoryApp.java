package com.tintme.repository;

import com.tintme.model.tintmeGratitudeEntry;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface tintmeGratitudeEntryRepositoryApp extends JpaRepository<tintmeGratitudeEntry, Long> {
    
    List<tintmeGratitudeEntry> findByUserOrderByDateDesc(tintmeUserApp user);
    
    Optional<tintmeGratitudeEntry> findByUserAndDate(tintmeUserApp user, LocalDate date);
    
    List<tintmeGratitudeEntry> findByUserAndIsPrivate(tintmeUserApp user, Boolean isPrivate);
}
