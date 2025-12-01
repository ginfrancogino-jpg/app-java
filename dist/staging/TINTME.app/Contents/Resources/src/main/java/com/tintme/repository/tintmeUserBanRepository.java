package com.tintme.repository;

import com.tintme.model.tintmeUserBan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface tintmeUserBanRepository extends JpaRepository<tintmeUserBan, Long> {
    
    Optional<tintmeUserBan> findByUsernameAndActiveTrue(String username);
    
    boolean existsByUsernameAndActiveTrue(String username);
}
