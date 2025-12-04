package com.tintme.repository;

import com.tintme.model.tintmeTrueColorsPost;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeTrueColorsPostRepositoryApp extends JpaRepository<tintmeTrueColorsPost, Long> {
    
    List<tintmeTrueColorsPost> findByAuthorOrderByCreatedAtDesc(tintmeUserApp author);
    
    List<tintmeTrueColorsPost> findByType(tintmeTrueColorsPost.PostType type);
    
    List<tintmeTrueColorsPost> findAllByOrderByCreatedAtDesc();
    
    List<tintmeTrueColorsPost> findByTagsContaining(String tag);
    
    List<tintmeTrueColorsPost> findByIsAuthentic(Boolean isAuthentic);
}
