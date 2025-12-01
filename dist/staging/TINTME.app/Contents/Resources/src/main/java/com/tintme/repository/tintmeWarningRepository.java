package com.tintme.repository;

import com.tintme.model.tintmeWarning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface tintmeWarningRepository extends JpaRepository<tintmeWarning, Long> {
    
    List<tintmeWarning> findByUsername(String username);
    
    List<tintmeWarning> findByUsernameOrderByTimestampDesc(String username);
    
    long countByUsernameAndTimestampAfter(String username, LocalDateTime after);
    
    List<tintmeWarning> findByUsernameAndTimestampAfter(String username, LocalDateTime after);
}
