package com.tintme.repository;

import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface tintmeUserRepositoryApp extends JpaRepository<tintmeUserApp, Long> {
    Optional<tintmeUserApp> findByUsername(String username);
    Optional<tintmeUserApp> findByEmail(String email);
    Optional<tintmeUserApp> findByPhoneNumber(String phoneNumber);
    Optional<tintmeUserApp> findByInviteCode(String inviteCode);
}
