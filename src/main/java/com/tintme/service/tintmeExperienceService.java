package com.tintme.service;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servizio per gestire il sistema di esperienza e livelli
 * 
 * Sistema XP:
 * - Messaggio in chat: +5 XP
 * - Post pubblicato: +15 XP
 * - Storia pubblicata: +10 XP
 * - Like ricevuto: +2 XP
 * - Commento ricevuto: +3 XP
 * - Login giornaliero: +10 XP
 * 
 * Formula livello: XP necessari = livello * 100
 * Livello 1 → 2: 100 XP
 * Livello 2 → 3: 200 XP
 * Livello 3 → 4: 300 XP
 * etc.
 */
@Service
public class tintmeExperienceService {
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    // Costanti XP per azioni
    public static final int XP_MESSAGE = 5;
    public static final int XP_POST = 15;
    public static final int XP_STORY = 10;
    public static final int XP_LIKE_RECEIVED = 2;
    public static final int XP_COMMENT_RECEIVED = 3;
    public static final int XP_DAILY_LOGIN = 10;
    
    /**
     * Calcola XP necessari per raggiungere il prossimo livello
     */
    public int getXpForLevel(int level) {
        return level * 100;
    }
    
    /**
     * Calcola il livello totale basato sugli XP totali
     */
    public int calculateTotalLevel(int totalXp) {
        int level = 1;
        int xpAccumulated = 0;
        
        while (true) {
            int xpNeeded = getXpForLevel(level);
            if (xpAccumulated + xpNeeded > totalXp) {
                break;
            }
            xpAccumulated += xpNeeded;
            level++;
        }
        
        return level;
    }
    
    /**
     * Calcola XP nel livello corrente
     */
    public int calculateCurrentLevelXp(int totalXp, int level) {
        int xpAccumulated = 0;
        for (int i = 1; i < level; i++) {
            xpAccumulated += getXpForLevel(i);
        }
        return totalXp - xpAccumulated;
    }
    
    /**
     * Aggiunge XP all'utente e aggiorna livello
     */
    @Transactional
    public void addExperience(tintmeUserApp user, int xpAmount) {
        if (user == null || xpAmount <= 0) {
            return;
        }
        
        // Aggiungi XP totali
        int newTotalXp = user.getExperiencePoints() + xpAmount;
        user.setExperiencePoints(newTotalXp);
        
        // Calcola nuovo livello
        int newLevel = calculateTotalLevel(newTotalXp);
        int oldLevel = user.getLevel();
        
        // Aggiorna livello e XP corrente
        user.setLevel(newLevel);
        user.setCurrentLevelXp(calculateCurrentLevelXp(newTotalXp, newLevel));
        
        // Salva utente
        userRepository.save(user);
        
        // Log level up
        if (newLevel > oldLevel) {
            System.out.println("🎉 " + user.getUsername() + " ha raggiunto il livello " + newLevel + "!");
        }
    }
    
    /**
     * Aggiunge XP per username
     */
    @Transactional
    public void addExperienceByUsername(String username, int xpAmount) {
        userRepository.findByUsername(username).ifPresent(user -> {
            addExperience(user, xpAmount);
        });
    }
    
    /**
     * Ottiene la percentuale di completamento del livello corrente
     */
    public double getLevelProgress(tintmeUserApp user) {
        if (user == null) return 0.0;
        
        int currentXp = user.getCurrentLevelXp();
        int xpNeeded = getXpForLevel(user.getLevel());
        
        return (double) currentXp / xpNeeded * 100.0;
    }
    
    /**
     * Ottiene XP rimanenti per il prossimo livello
     */
    public int getXpToNextLevel(tintmeUserApp user) {
        if (user == null) return 0;
        
        int xpNeeded = getXpForLevel(user.getLevel());
        return xpNeeded - user.getCurrentLevelXp();
    }
    
    /**
     * Ricompensa per messaggio inviato
     */
    @Transactional
    public void rewardMessage(String username) {
        addExperienceByUsername(username, XP_MESSAGE);
    }
    
    /**
     * Ricompensa per post pubblicato
     */
    @Transactional
    public void rewardPost(String username) {
        addExperienceByUsername(username, XP_POST);
    }
    
    /**
     * Ricompensa per storia pubblicata
     */
    @Transactional
    public void rewardStory(String username) {
        addExperienceByUsername(username, XP_STORY);
    }
    
    /**
     * Ricompensa per like ricevuto
     */
    @Transactional
    public void rewardLikeReceived(String username) {
        addExperienceByUsername(username, XP_LIKE_RECEIVED);
    }
    
    /**
     * Ricompensa per commento ricevuto
     */
    @Transactional
    public void rewardCommentReceived(String username) {
        addExperienceByUsername(username, XP_COMMENT_RECEIVED);
    }
    
    /**
     * Ricompensa per login giornaliero
     */
    @Transactional
    public void rewardDailyLogin(String username) {
        addExperienceByUsername(username, XP_DAILY_LOGIN);
    }
    
    /**
     * Ottiene il colore del livello (per UI)
     */
    public String getLevelColor(int level) {
        if (level < 5) return "#95A5A6"; // Grigio - Novizio
        if (level < 10) return "#3498DB"; // Blu - Principiante
        if (level < 20) return "#2ECC71"; // Verde - Esperto
        if (level < 30) return "#F39C12"; // Arancione - Veterano
        if (level < 50) return "#E74C3C"; // Rosso - Maestro
        if (level < 75) return "#9B59B6"; // Viola - Leggenda
        return "#FFD700"; // Oro - Divino
    }
    
    /**
     * Ottiene il titolo del livello
     */
    public String getLevelTitle(int level) {
        if (level < 5) return "Novizio";
        if (level < 10) return "Principiante";
        if (level < 20) return "Esperto";
        if (level < 30) return "Veterano";
        if (level < 50) return "Maestro";
        if (level < 75) return "Leggenda";
        return "Divino";
    }
}
