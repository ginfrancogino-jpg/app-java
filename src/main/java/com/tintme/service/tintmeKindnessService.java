package com.tintme.service;

import com.tintme.model.tintmeKindnessMessage;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeKindnessMessageRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class tintmeKindnessService {

    @Autowired
    private tintmeKindnessMessageRepositoryApp messageRepository;

    public tintmeKindnessMessage postMessage(tintmeUserApp author, String message, boolean isAnonymous, String colorTag) {
        tintmeKindnessMessage kindnessMessage = new tintmeKindnessMessage();
        kindnessMessage.setAuthor(isAnonymous ? null : author);
        kindnessMessage.setMessage(message);
        kindnessMessage.setIsAnonymous(isAnonymous);
        kindnessMessage.setColorTag(colorTag);
        
        return messageRepository.save(kindnessMessage);
    }

    public List<tintmeKindnessMessage> getAllMessages() {
        return messageRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<tintmeKindnessMessage> getMessagesByColor(String color) {
        return messageRepository.findByColorTag(color);
    }

    public tintmeKindnessMessage addHeart(Long messageId) {
        tintmeKindnessMessage message = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        
        message.addHeart();
        return messageRepository.save(message);
    }

    public tintmeKindnessMessage addStar(Long messageId) {
        tintmeKindnessMessage message = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        
        message.addStar();
        return messageRepository.save(message);
    }

    public Optional<tintmeKindnessMessage> getMessage(Long id) {
        return messageRepository.findById(id);
    }
}
