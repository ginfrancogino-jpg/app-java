package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import org.springframework.ui.Model;

/**
 * Controller base con metodi helper comuni
 */
public abstract class tintmeBaseController {
    
    /**
     * Aggiunge i dati utente e XP al model per la sidebar
     */
    protected void addUserDataToModel(tintmeUserApp user, Model model) {
        // Calcola livello e XP
        int currentXP = user.getExperiencePoints();
        int currentLevel = user.getLevel();
        int xpForNextLevel = calculateXPForLevel(currentLevel + 1);
        int xpInCurrentLevel = currentXP - calculateXPForLevel(currentLevel);
        int xpNeededForNext = xpForNextLevel - calculateXPForLevel(currentLevel);
        int xpRemaining = xpForNextLevel - currentXP;
        double progressPercent = (double) xpInCurrentLevel / xpNeededForNext * 100;
        
        // Passa i dati al template
        model.addAttribute("user", user);
        model.addAttribute("currentXP", xpInCurrentLevel);
        model.addAttribute("xpForNextLevel", xpNeededForNext);
        model.addAttribute("xpRemaining", xpRemaining);
        model.addAttribute("progressPercent", Math.round(progressPercent));
        model.addAttribute("currentLevel", currentLevel);
        model.addAttribute("nextLevel", currentLevel + 1);
    }
    
    /**
     * Calcola XP necessari per raggiungere un certo livello
     */
    private int calculateXPForLevel(int level) {
        return level * 100; // 100 XP per livello
    }
}
