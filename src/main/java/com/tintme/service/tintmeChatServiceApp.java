package com.tintme.service;

import com.tintme.model.tintmeMessageApp;
import com.tintme.repository.tintmeMessageRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class tintmeChatServiceApp {
    private final SimpMessagingTemplate messagingTemplate;
    private final tintmeMessageRepository messageRepository;
    private final tintmeModerationService moderationService;
    private final tintmeExperienceService experienceService;
    private final List<String> connectedUsers = new ArrayList<>();

    public tintmeChatServiceApp(SimpMessagingTemplate messagingTemplate, 
                                 tintmeMessageRepository messageRepository,
                                 tintmeModerationService moderationService,
                                 tintmeExperienceService experienceService) {
        this.messagingTemplate = messagingTemplate;
        this.messageRepository = messageRepository;
        this.moderationService = moderationService;
        this.experienceService = experienceService;
    }

    public void addUser(String username) {
        if (!connectedUsers.contains(username)) {
            connectedUsers.add(username);
        }
    }

    public void removeUser(String username) {
        connectedUsers.remove(username);
    }

    public tintmeModerationService.ModerationResult sendMessage(String sender, String content) {
        // Analizza il messaggio con il bot di moderazione
        tintmeModerationService.ModerationResult moderationResult = 
            moderationService.analyzeMessage(sender, content);
        
        if (!moderationResult.isAllowed()) {
            // Messaggio bloccato - invia notifica all'utente
            tintmeMessageApp warningMsg = new tintmeMessageApp(
                "🤖 BOT MODERATORE",
                "⚠️ Messaggio di @" + sender + " bloccato: " + moderationResult.getReason()
            );
            messagingTemplate.convertAndSend("/topic/messages", warningMsg);
            return moderationResult;
        }
        
        // Messaggio approvato - salvalo e invialo
        tintmeMessageApp message = new tintmeMessageApp(sender, content);
        messageRepository.save(message);
        messagingTemplate.convertAndSend("/topic/messages", message);
        
        // 🎮 Assegna XP per il messaggio inviato
        experienceService.rewardMessage(sender);
        
        return moderationResult;
    }

    public void broadcastMessage(tintmeMessageApp message) {
        // ensure timestamp is set
        if (message.getTimestamp() == null) {
            message.setTimestamp(java.time.LocalDateTime.now());
        }
        // Salva il messaggio nel database
        messageRepository.save(message);
        // Invia il messaggio via WebSocket
        messagingTemplate.convertAndSend("/topic/messages", message);
    }
    
    /**
     * Recupera tutti i messaggi salvati nel database
     */
    public List<tintmeMessageApp> getAllMessages() {
        return messageRepository.findAllByOrderByTimestampAsc();
    }
    
    /**
     * Recupera gli ultimi messaggi
     */
    public List<tintmeMessageApp> getRecentMessages() {
        List<tintmeMessageApp> messages = messageRepository.findRecentMessages();
        // Inverti l'ordine per mostrare dal più vecchio al più recente
        java.util.Collections.reverse(messages);
        return messages;
    }

    public List<String> getConnectedUsers() {
        return connectedUsers;
    }
}