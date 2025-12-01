package com.tintme.service;

import com.tintme.model.tintmePrivateMessage;
import com.tintme.model.tintmePrivateChatApp;
import com.tintme.repository.tintmePrivateMessageRepository;
import com.tintme.repository.tintmePrivateChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class tintmePrivateChatService {

    private final SimpMessagingTemplate messagingTemplate;
    private final tintmePrivateMessageRepository messageRepository;
    private final tintmePrivateChatRepository chatRepository;

    @Autowired
    public tintmePrivateChatService(SimpMessagingTemplate messagingTemplate,
                                   tintmePrivateMessageRepository messageRepository,
                                   tintmePrivateChatRepository chatRepository) {
        this.messagingTemplate = messagingTemplate;
        this.messageRepository = messageRepository;
        this.chatRepository = chatRepository;
    }

    /**
     * Genera un link univoco per creare una nuova chat privata
     */
    public String generateChatLink(String initiatorUsername) {
        String chatId = UUID.randomUUID().toString();
        return chatId;
    }

    /**
     * Crea o recupera una chat tra due utenti
     */
    public tintmePrivateChatApp createOrGetChat(String chatId, String user1, String user2) {
        // Prima controlla se esiste già una chat tra questi due utenti
        Optional<tintmePrivateChatApp> existingChat = chatRepository.findChatBetweenUsers(user1, user2);
        if (existingChat.isPresent()) {
            return existingChat.get();
        }
        
        // Se non esiste, crea una nuova chat
        tintmePrivateChatApp newChat = new tintmePrivateChatApp(chatId, user1, user2);
        return chatRepository.save(newChat);
    }

    /**
     * Invia un messaggio privato e lo salva nel database
     */
    public tintmePrivateMessage sendMessage(String chatId, String sender, String receiver, String content) {
        // Crea e salva il messaggio
        tintmePrivateMessage message = new tintmePrivateMessage(chatId, sender, receiver, content);
        messageRepository.save(message);
        
        // Aggiorna l'ultimo messaggio nella chat
        Optional<tintmePrivateChatApp> chatOpt = chatRepository.findByChatId(chatId);
        if (chatOpt.isPresent()) {
            tintmePrivateChatApp chat = chatOpt.get();
            chat.setLastMessage(content);
            chat.setLastMessageTime(LocalDateTime.now());
            chatRepository.save(chat);
        }
        
        // Invia via WebSocket (opzionale per versione web)
        messagingTemplate.convertAndSend("/topic/private/" + chatId, message);
        
        return message;
    }

    /**
     * Recupera tutti i messaggi di una chat specifica
     */
    public List<tintmePrivateMessage> getChatMessages(String chatId) {
        return messageRepository.findAllByChatIdOrderByTimestampAsc(chatId);
    }

    /**
     * Recupera tutte le chat di un utente
     */
    public List<tintmePrivateChatApp> getUserChats(String username) {
        return chatRepository.findAllChatsByUsername(username);
    }

    /**
     * Ottiene l'altra persona nella chat
     */
    public String getOtherUser(tintmePrivateChatApp chat, String currentUsername) {
        return chat.getUser1().equals(currentUsername) ? chat.getUser2() : chat.getUser1();
    }
    
    /**
     * Accetta un invito alla chat tramite link
     */
    public tintmePrivateChatApp acceptChatInvite(String chatId, String inviterUsername, String accepterUsername) {
        // Controlla se esiste già una chat con questo ID
        Optional<tintmePrivateChatApp> existingChat = chatRepository.findByChatId(chatId);
        if (existingChat.isPresent()) {
            return existingChat.get();
        }
        
        // Crea la nuova chat
        return createOrGetChat(chatId, inviterUsername, accepterUsername);
    }
}
