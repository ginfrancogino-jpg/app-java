package com.tintme.repository;

import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeUserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface tintmeUserProfileRepositoryApp extends JpaRepository<tintmeUserProfile, Long> {
    
    Optional<tintmeUserProfile> findByUser(tintmeUserApp user);
    
    Optional<tintmeUserProfile> findByUserId(Long userId);
}
