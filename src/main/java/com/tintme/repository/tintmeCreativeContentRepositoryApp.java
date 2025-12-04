package com.tintme.repository;

import com.tintme.model.tintmeCreativeContent;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmeCreativeContentRepositoryApp extends JpaRepository<tintmeCreativeContent, Long> {
    
    List<tintmeCreativeContent> findByAuthorOrderByCreatedAtDesc(tintmeUserApp author);
    
    List<tintmeCreativeContent> findByContentType(tintmeCreativeContent.ContentType contentType);
    
    List<tintmeCreativeContent> findAllByOrderByCreatedAtDesc();
    
    List<tintmeCreativeContent> findByTagsContaining(String tag);
}
