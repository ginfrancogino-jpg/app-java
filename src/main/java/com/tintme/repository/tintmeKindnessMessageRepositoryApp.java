package com.tintme.repository;

import com.tintme.model.tintmeKindnessMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeKindnessMessageRepositoryApp extends JpaRepository<tintmeKindnessMessage, Long> {
    
    List<tintmeKindnessMessage> findAllByOrderByCreatedAtDesc();
    
    List<tintmeKindnessMessage> findByColorTag(String colorTag);
    
    List<tintmeKindnessMessage> findByIsAnonymous(Boolean isAnonymous);
}
