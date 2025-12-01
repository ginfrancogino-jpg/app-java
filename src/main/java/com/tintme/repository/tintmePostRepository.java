package com.tintme.repository;

import com.tintme.model.tintmePost;
import com.tintme.model.tintmeUserApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmePostRepository extends JpaRepository<tintmePost, Long> {
    List<tintmePost> findByUserOrderByCreatedAtDesc(tintmeUserApp user);
    List<tintmePost> findAllByOrderByCreatedAtDesc();
}
