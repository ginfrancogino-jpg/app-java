package com.tintme.controller;

import com.tintme.model.tintmeKindnessMessage;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeKindnessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/kindness")
public class tintmeKindnessControllerApp {

    @Autowired
    private tintmeKindnessService kindnessService;

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @GetMapping("/messages")
    public ResponseEntity<List<tintmeKindnessMessage>> getAllMessages() {
        return ResponseEntity.ok(kindnessService.getAllMessages());
    }

    @GetMapping("/messages/color/{color}")
    public ResponseEntity<List<tintmeKindnessMessage>> getMessagesByColor(@PathVariable String color) {
        return ResponseEntity.ok(kindnessService.getMessagesByColor(color));
    }

    @PostMapping("/messages")
    public ResponseEntity<tintmeKindnessMessage> postMessage(
            Principal principal,
            @RequestBody Map<String, Object> request) {
        
        tintmeUserApp user = null;
        if (principal != null) {
            user = userRepository.findByUsername(principal.getName()).orElse(null);
        }
        
        String message = (String) request.get("message");
        boolean isAnonymous = (Boolean) request.getOrDefault("isAnonymous", false);
        String colorTag = (String) request.get("colorTag");
        
        tintmeKindnessMessage posted = kindnessService.postMessage(user, message, isAnonymous, colorTag);
        return ResponseEntity.ok(posted);
    }

    @PostMapping("/messages/{id}/heart")
    public ResponseEntity<tintmeKindnessMessage> addHeart(@PathVariable Long id) {
        return ResponseEntity.ok(kindnessService.addHeart(id));
    }

    @PostMapping("/messages/{id}/star")
    public ResponseEntity<tintmeKindnessMessage> addStar(@PathVariable Long id) {
        return ResponseEntity.ok(kindnessService.addStar(id));
    }
}
