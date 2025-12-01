package com.tintme.repository;

import com.tintme.model.tintmePrivateChatApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface tintmePrivateChatRepository extends JpaRepository<tintmePrivateChatApp, Long> {
    
    Optional<tintmePrivateChatApp> findByChatId(String chatId);
    
    @Query("SELECT c FROM tintmePrivateChatApp c WHERE c.user1 = ?1 OR c.user2 = ?1 ORDER BY c.lastMessageTime DESC")
    List<tintmePrivateChatApp> findAllChatsByUsername(String username);
    
    @Query("SELECT c FROM tintmePrivateChatApp c WHERE (c.user1 = ?1 AND c.user2 = ?2) OR (c.user1 = ?2 AND c.user2 = ?1)")
    Optional<tintmePrivateChatApp> findChatBetweenUsers(String user1, String user2);
}
