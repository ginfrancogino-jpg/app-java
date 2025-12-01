package com.tintme.repository;

import com.tintme.model.tintmeMessageApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeMessageRepository extends JpaRepository<tintmeMessageApp, Long> {
    
    /**
     * Recupera tutti i messaggi ordinati per timestamp (dal più vecchio al più recente)
     */
    List<tintmeMessageApp> findAllByOrderByTimestampAsc();
    
    /**
     * Recupera gli ultimi N messaggi ordinati per timestamp
     */
    @Query(value = "SELECT m FROM tintmeMessageApp m ORDER BY m.timestamp DESC")
    List<tintmeMessageApp> findRecentMessages();
}
