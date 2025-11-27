package com.example.widgetable.service;

import com.example.widgetable.model.tintmePrivateMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class tintmePrivateChatService {

    private final SimpMessagingTemplate messagingTemplate;

    public tintmePrivateChatService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendPrivateMessage(String roomId, tintmePrivateMessage message) {
        messagingTemplate.convertAndSend("/topic/private/" + roomId, message);
    }
}
