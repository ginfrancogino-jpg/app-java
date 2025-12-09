package com.tintme.repository;

import com.tintme.model.tintmeSocialPostApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeSocialPostRepositoryApp extends JpaRepository<tintmeSocialPostApp, Long> {
    List<tintmeSocialPostApp> findAllByOrderByCreatedAtDesc();
    List<tintmeSocialPostApp> findByHashtagsContaining(String hashtag);
}
