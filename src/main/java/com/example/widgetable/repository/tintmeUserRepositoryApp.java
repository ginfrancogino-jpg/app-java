package com.example.widgetable.repository;

import com.example.widgetable.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface tintmeUserRepositoryApp extends JpaRepository<tintmeUserApp, Long> {
    Optional<tintmeUserApp> findByUsername(String username);
}
