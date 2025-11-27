package com.example.widgetable.service;

import com.example.widgetable.model.tintmeMessageApp;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class tintmeChatServiceApp {
    private final SimpMessagingTemplate messagingTemplate;
    private final List<String> connectedUsers = new ArrayList<>();

    public tintmeChatServiceApp(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void addUser(String username) {
        if (!connectedUsers.contains(username)) {
            connectedUsers.add(username);
        }
    }

    public void removeUser(String username) {
        connectedUsers.remove(username);
    }

    public void sendMessage(String sender, String content) {
        messagingTemplate.convertAndSend("/topic/messages", new tintmeMessageApp(sender, content));
    }

    public void broadcastMessage(tintmeMessageApp message) {
        // ensure timestamp is set
        if (message.getTimestamp() == null) {
            message.setTimestamp(java.time.LocalDateTime.now());
        }
        messagingTemplate.convertAndSend("/topic/messages", message);
    }

    public List<String> getConnectedUsers() {
        return connectedUsers;
    }
}