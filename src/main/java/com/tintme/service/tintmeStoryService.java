package com.tintme.service;

import com.tintme.model.tintmeStory;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeStoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class tintmeStoryService {
    
    @Autowired
    private tintmeStoryRepository storyRepository;
    
    /**
     * Crea una nuova story
     */
    public tintmeStory createStory(tintmeUserApp user, String mediaPath, String mediaType, String caption) {
        tintmeStory story = new tintmeStory(user, mediaPath, mediaType);
        story.setCaption(caption);
        return storyRepository.save(story);
    }
    
    /**
     * Ottieni tutte le storie attive (non scadute)
     */
    public List<tintmeStory> getActiveStories() {
        return storyRepository.findByExpiresAtAfterOrderByCreatedAtDesc(LocalDateTime.now())
            .stream()
            .filter(story -> !story.isExpired())
            .collect(Collectors.toList());
    }
    
    /**
     * Ottieni le storie di un utente specifico
     */
    public List<tintmeStory> getUserStories(tintmeUserApp user) {
        return storyRepository.findByUserOrderByCreatedAtDesc(user)
            .stream()
            .filter(story -> !story.isExpired())
            .collect(Collectors.toList());
    }
    
    /**
     * Incrementa le visualizzazioni di una story
     */
    public boolean viewStory(Long storyId) {
        Optional<tintmeStory> storyOpt = storyRepository.findById(storyId);
        if (storyOpt.isPresent()) {
            tintmeStory story = storyOpt.get();
            if (!story.isExpired()) {
                story.incrementViews();
                storyRepository.save(story);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Elimina una story
     */
    public boolean deleteStory(Long storyId, tintmeUserApp user) {
        Optional<tintmeStory> storyOpt = storyRepository.findById(storyId);
        if (storyOpt.isPresent()) {
            tintmeStory story = storyOpt.get();
            if (story.getUser().getId().equals(user.getId())) {
                storyRepository.delete(story);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Task schedulato che elimina le storie scadute ogni ora
     */
    @Scheduled(fixedRate = 3600000) // Ogni ora
    @Transactional
    public void cleanupExpiredStories() {
        storyRepository.deleteByExpiresAtBefore(LocalDateTime.now());
        System.out.println("🧹 Storie scadute eliminate");
    }
}
