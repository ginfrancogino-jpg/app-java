package com.tintme.repository;

import com.tintme.model.tintmeSocialLikeApp;
import com.tintme.model.tintmeSocialPostApp;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface tintmeSocialLikeRepositoryApp extends JpaRepository<tintmeSocialLikeApp, Long> {
    Optional<tintmeSocialLikeApp> findByPostAndUser(tintmeSocialPostApp post, tintmeUserApp user);
    Long countByPost(tintmeSocialPostApp post);
    boolean existsByPostAndUser(tintmeSocialPostApp post, tintmeUserApp user);
}
