package com.tintme.controller;

import com.tintme.model.tintmeGratitudeEntry;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeGratitudeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/gratitude")
public class tintmeGratitudeControllerApp {

    @Autowired
    private tintmeGratitudeService gratitudeService;

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @GetMapping("/my-entries")
    public ResponseEntity<List<tintmeGratitudeEntry>> getMyEntries(Principal principal) {
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return ResponseEntity.ok(gratitudeService.getUserEntries(user));
    }

    @GetMapping("/today")
    public ResponseEntity<tintmeGratitudeEntry> getTodayEntry(Principal principal) {
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return gratitudeService.getTodayEntry(user)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    public ResponseEntity<tintmeGratitudeEntry> createEntry(
            Principal principal,
            @RequestBody Map<String, String> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String content = request.get("content");
        String colorMood = request.get("colorMood");
        
        tintmeGratitudeEntry entry = gratitudeService.createEntry(user, content, colorMood);
        return ResponseEntity.ok(entry);
    }

    @PostMapping("/{id}/toggle-privacy")
    public ResponseEntity<tintmeGratitudeEntry> togglePrivacy(@PathVariable Long id) {
        return ResponseEntity.ok(gratitudeService.togglePrivacy(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Long id) {
        gratitudeService.deleteEntry(id);
        return ResponseEntity.ok().build();
    }
}
