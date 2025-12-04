package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeUserProfile;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
public class tintmeProfileControllerApp {

    @Autowired
    private tintmeProfileService profileService;

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @GetMapping("/me")
    public ResponseEntity<tintmeUserProfile> getMyProfile(Principal principal) {
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return profileService.getProfile(user)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.ok(profileService.createProfile(user)));
    }

    @PostMapping("/mood")
    public ResponseEntity<tintmeUserProfile> updateMood(
            Principal principal,
            @RequestBody Map<String, String> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        tintmeUserProfile.Mood mood = tintmeUserProfile.Mood.valueOf(request.get("mood"));
        tintmeUserProfile updated = profileService.updateMood(user.getId(), mood);
        
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/color")
    public ResponseEntity<tintmeUserProfile> updateColor(
            Principal principal,
            @RequestBody Map<String, String> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String color = request.get("color");
        tintmeUserProfile updated = profileService.updateColor(user.getId(), color);
        
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/mood-note")
    public ResponseEntity<tintmeUserProfile> updateMoodNote(
            Principal principal,
            @RequestBody Map<String, String> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String note = request.get("note");
        tintmeUserProfile updated = profileService.updateMoodNote(user.getId(), note);
        
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/drawing")
    public ResponseEntity<tintmeUserProfile> saveDrawing(
            Principal principal,
            @RequestBody Map<String, String> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String drawingData = request.get("drawingData");
        tintmeUserProfile updated = profileService.saveDrawing(user.getId(), drawingData);
        
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/values")
    public ResponseEntity<tintmeUserProfile> updateValues(
            Principal principal,
            @RequestBody Map<String, String> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String values = request.get("values");
        tintmeUserProfile updated = profileService.updatePersonalValues(user.getId(), values);
        
        return ResponseEntity.ok(updated);
    }
}
