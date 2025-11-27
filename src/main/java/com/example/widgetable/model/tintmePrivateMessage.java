package com.example.widgetable.model;

import java.time.LocalDateTime;

public class tintmePrivateMessage {
    private String sender;
    private String content;
    private LocalDateTime timestamp;

    public tintmePrivateMessage() {
        this.timestamp = LocalDateTime.now();
    }

    public tintmePrivateMessage(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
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
