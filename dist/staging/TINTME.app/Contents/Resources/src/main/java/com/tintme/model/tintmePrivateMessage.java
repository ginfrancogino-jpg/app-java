package com.tintme.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
public class tintmePrivateMessage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String chatId;
    
    @Column(nullable = false)
    private String sender;
    
    @Column(nullable = false)
    private String receiver;
    
    @Column(length = 2000)
    private String content;
    
    private LocalDateTime timestamp;

    public tintmePrivateMessage() {
        this.timestamp = LocalDateTime.now();
    }

    public tintmePrivateMessage(String chatId, String sender, String receiver, String content) {
        this.chatId = chatId;
        this.sender = sender;
        this.receiver = receiver;
        this.content = content;
        this.timestamp = LocalDateTime.now();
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

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }
    
    public String getReceiver() {
        return receiver;
    }
    
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
