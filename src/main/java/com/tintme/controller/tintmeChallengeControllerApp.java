package com.tintme.controller;

import com.tintme.model.tintmeKindnessChallenge;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeChallengeService;
import com.tintme.service.tintmeExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/challenges")
public class tintmeChallengeControllerApp {

    @Autowired
    private tintmeChallengeService challengeService;

    @Autowired
    private tintmeExperienceService experienceService;

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @GetMapping("/daily")
    public ResponseEntity<tintmeKindnessChallenge> getDailyChallenge() {
        return ResponseEntity.ok(challengeService.getDailyChallenge());
    }

    @GetMapping("/all")
    public ResponseEntity<List<tintmeKindnessChallenge>> getAllChallenges() {
        return ResponseEntity.ok(challengeService.getAllChallenges());
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Map<String, Object>> completeChallenge(
            @PathVariable Long id,
            Principal principal) {
        
        tintmeKindnessChallenge challenge = challengeService.getChallengeById(id)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));
        
        // Assegna XP all'utente tramite username
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        experienceService.addExperience(user, challenge.getXpReward());
        int xpGained = challenge.getXpReward();
        
        Map<String, Object> response = new HashMap<>();
        response.put("challenge", challenge);
        response.put("xpGained", xpGained);
        response.put("message", "Sfida completata! +" + xpGained + " XP");
        
        return ResponseEntity.ok(response);
    }
}
