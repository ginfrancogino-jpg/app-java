package com.tintme.repository;

import com.tintme.model.tintmeSocialCommentApp;
import com.tintme.model.tintmeSocialPostApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeSocialCommentRepositoryApp extends JpaRepository<tintmeSocialCommentApp, Long> {
    List<tintmeSocialCommentApp> findByPostOrderByCreatedAtDesc(tintmeSocialPostApp post);
    Long countByPost(tintmeSocialPostApp post);
}
