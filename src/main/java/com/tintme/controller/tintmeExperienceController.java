package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeExperienceService;
import com.tintme.util.ProfileImageGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller per gestire XP e sistema di livelli
 */
@Controller
@RequestMapping("/xp")
public class tintmeExperienceController {
    
    @Autowired
    private tintmeExperienceService experienceService;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    private static final String XP_PROFILES_DIR = System.getProperty("user.home") + "/.tintme/xp_profiles/";
    
    /**
     * Pagina classifica utenti per livello/XP
     */
    @GetMapping("/leaderboard")
    public String showLeaderboard(Model model, javax.servlet.http.HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        List<tintmeUserApp> allUsers = userRepository.findAll();
        
        // Ordina per livello e XP totali
        List<tintmeUserApp> sortedUsers = allUsers.stream()
            .sorted((u1, u2) -> {
                int levelCompare = Integer.compare(u2.getLevel(), u1.getLevel());
                if (levelCompare != 0) return levelCompare;
                return Integer.compare(u2.getExperiencePoints(), u1.getExperiencePoints());
            })
            .collect(Collectors.toList());
        
        model.addAttribute("users", sortedUsers);
        model.addAttribute("experienceService", experienceService);
        
        return "tintme-leaderboard";
    }
    
    /**
     * API: Ottieni statistiche XP utente
     */
    @GetMapping("/api/stats/{username}")
    @ResponseBody
    public ResponseEntity<?> getUserStats(@PathVariable String username) {
        Optional<tintmeUserApp> userOpt = userRepository.findByUsername(username);
        
        if (!userOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        tintmeUserApp user = userOpt.get();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("username", user.getUsername());
        stats.put("level", user.getLevel());
        stats.put("totalXp", user.getExperiencePoints());
        stats.put("currentLevelXp", user.getCurrentLevelXp());
        stats.put("xpForNextLevel", experienceService.getXpForLevel(user.getLevel()));
        stats.put("xpToNextLevel", experienceService.getXpToNextLevel(user));
        stats.put("levelProgress", experienceService.getLevelProgress(user));
        stats.put("levelColor", experienceService.getLevelColor(user.getLevel()));
        stats.put("levelTitle", experienceService.getLevelTitle(user.getLevel()));
        
        return ResponseEntity.ok(stats);
    }
    
    /**
     * API: Genera immagine profilo con barra XP
     */
    @PostMapping("/api/generate-profile-image")
    @ResponseBody
    public ResponseEntity<?> generateProfileImage(@RequestParam String username) {
        Optional<tintmeUserApp> userOpt = userRepository.findByUsername(username);
        if (!userOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        tintmeUserApp user = userOpt.get();
        
        try {
            // Se l'utente non ha immagine profilo, usa default
            String originalPath = user.getProfileImagePath();
            if (originalPath == null || !new File(originalPath).exists()) {
                return ResponseEntity.badRequest()
                    .body("Nessuna immagine profilo trovata. Carica prima un'immagine.");
            }
            
            // Genera immagine con XP bar
            File generatedFile = ProfileImageGenerator.generateAndSaveProfileWithXp(
                originalPath,
                user,
                experienceService,
                XP_PROFILES_DIR
            );
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("imagePath", generatedFile.getAbsolutePath());
            response.put("message", "Immagine profilo con barra XP generata!");
            
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            return ResponseEntity.status(500)
                .body("Errore generazione immagine: " + e.getMessage());
        }
    }
    
    /**
     * API: Assegna XP manualmente (solo admin)
     */
    @PostMapping("/api/award-xp")
    @ResponseBody
    public ResponseEntity<?> awardXp(
            @RequestParam String adminUsername,
            @RequestParam String targetUsername,
            @RequestParam int xpAmount,
            @RequestParam(required = false) String reason) {
        
        // Verifica che sia admin
        Optional<tintmeUserApp> adminOpt = userRepository.findByUsername(adminUsername);
        if (!adminOpt.isPresent() || !"ADMIN".equals(adminOpt.get().getRole())) {
            return ResponseEntity.status(403).body("Solo gli admin possono assegnare XP");
        }
        
        // Assegna XP
        Optional<tintmeUserApp> targetOpt = userRepository.findByUsername(targetUsername);
        if (!targetOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        tintmeUserApp target = targetOpt.get();
        int oldLevel = target.getLevel();
        
        experienceService.addExperience(target, xpAmount);
        
        // Ricarica utente per dati aggiornati
        target = userRepository.findByUsername(targetUsername).get();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("username", targetUsername);
        response.put("xpAwarded", xpAmount);
        response.put("newTotalXp", target.getExperiencePoints());
        response.put("newLevel", target.getLevel());
        response.put("leveledUp", target.getLevel() > oldLevel);
        response.put("reason", reason != null ? reason : "XP bonus dall'admin");
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * API: Ottieni top 10 utenti per livello
     */
    @GetMapping("/api/top-users")
    @ResponseBody
    public ResponseEntity<?> getTopUsers(@RequestParam(defaultValue = "10") int limit) {
        List<tintmeUserApp> allUsers = userRepository.findAll();
        
        List<Map<String, Object>> topUsers = allUsers.stream()
            .sorted((u1, u2) -> {
                int levelCompare = Integer.compare(u2.getLevel(), u1.getLevel());
                if (levelCompare != 0) return levelCompare;
                return Integer.compare(u2.getExperiencePoints(), u1.getExperiencePoints());
            })
            .limit(limit)
            .map(user -> {
                Map<String, Object> userInfo = new HashMap<>();
                userInfo.put("username", user.getUsername());
                userInfo.put("level", user.getLevel());
                userInfo.put("totalXp", user.getExperiencePoints());
                userInfo.put("levelTitle", experienceService.getLevelTitle(user.getLevel()));
                userInfo.put("levelColor", experienceService.getLevelColor(user.getLevel()));
                return userInfo;
            })
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(topUsers);
    }
}
