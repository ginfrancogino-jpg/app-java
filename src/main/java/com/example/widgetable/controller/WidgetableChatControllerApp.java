package com.example.widgetable.controller;

import com.example.widgetable.model.WidgetableMessageApp;
import com.example.widgetable.service.WidgetableChatServiceApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WidgetableChatControllerApp {

    private final WidgetableChatServiceApp chatService;

    @Autowired
    public WidgetableChatControllerApp(WidgetableChatServiceApp chatService) {
        this.chatService = chatService;
    }

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public WidgetableMessageApp sendMessage(WidgetableMessageApp message) {
        chatService.broadcastMessage(message);
        return message;
    }
}