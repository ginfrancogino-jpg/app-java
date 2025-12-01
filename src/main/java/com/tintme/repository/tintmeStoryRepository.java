package com.tintme.repository;

import com.tintme.model.tintmeStory;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface tintmeStoryRepository extends JpaRepository<tintmeStory, Long> {
    List<tintmeStory> findByUserOrderByCreatedAtDesc(tintmeUserApp user);
    List<tintmeStory> findByExpiresAtAfterOrderByCreatedAtDesc(LocalDateTime now);
    void deleteByExpiresAtBefore(LocalDateTime now);
}
