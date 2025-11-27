package com.example.widgetable.controller;

import com.example.widgetable.model.tintmeMessageApp;
import com.example.widgetable.service.tintmeChatServiceApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class tintmeChatControllerApp {

    private final tintmeChatServiceApp chatService;

    @Autowired
    public tintmeChatControllerApp(tintmeChatServiceApp chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public tintmeMessageApp sendMessage(tintmeMessageApp message) {
        chatService.broadcastMessage(message);
        return message;
    }
}