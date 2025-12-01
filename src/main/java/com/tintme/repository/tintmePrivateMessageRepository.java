package com.tintme.repository;

import com.tintme.model.tintmePrivateMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface tintmePrivateMessageRepository extends JpaRepository<tintmePrivateMessage, Long> {
    
    @Query("SELECT m FROM tintmePrivateMessage m WHERE m.chatId = ?1 ORDER BY m.timestamp ASC")
    List<tintmePrivateMessage> findAllByChatIdOrderByTimestampAsc(String chatId);
    
    @Query("SELECT m FROM tintmePrivateMessage m WHERE m.chatId = ?1 ORDER BY m.timestamp DESC")
    List<tintmePrivateMessage> findTopByChatIdOrderByTimestampDesc(String chatId);
}
