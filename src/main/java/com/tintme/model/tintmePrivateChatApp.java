package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class tintmePrivateChatApp {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String chatId;
    
    @Column(nullable = false)
    private String user1;
    
    @Column(nullable = false)
    private String user2;
    
    private String lastMessage;
    
    private LocalDateTime lastMessageTime;
    
    private LocalDateTime createdAt;
    
    public tintmePrivateChatApp() {
        this.createdAt = LocalDateTime.now();
    }
    
    public tintmePrivateChatApp(String chatId, String user1, String user2) {
        this.chatId = chatId;
        this.user1 = user1;
        this.user2 = user2;
        this.createdAt = LocalDateTime.now();
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getChatId() {
        return chatId;
    }
    
    public void setChatId(String chatId) {
        this.chatId = chatId;
    }
    
    public String getUser1() {
        return user1;
    }
    
    public void setUser1(String user1) {
        this.user1 = user1;
    }
    
    public String getUser2() {
        return user2;
    }
    
    public void setUser2(String user2) {
        this.user2 = user2;
    }
    
    public String getLastMessage() {
        return lastMessage;
    }
    
    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
    }
    
    public LocalDateTime getLastMessageTime() {
        return lastMessageTime;
    }
    
    public void setLastMessageTime(LocalDateTime lastMessageTime) {
        this.lastMessageTime = lastMessageTime;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
