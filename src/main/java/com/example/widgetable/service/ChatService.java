package com.example.widgetable.service;

import com.example.widgetable.model.Message;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChatService {
    private final SimpMessagingTemplate messagingTemplate;
    private final List<String> connectedUsers = new ArrayList<>();

    public ChatService(SimpMessagingTemplate messagingTemplate) {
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
        messagingTemplate.convertAndSend("/topic/messages", new Message(sender, content));
    }

    public void broadcastMessage(Message message) {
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