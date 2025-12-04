package com.tintme.controller;

import com.tintme.model.tintmeCreativeContent;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeCreativeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/creative")
public class tintmeCreativeControllerApp {

    @Autowired
    private tintmeCreativeService creativeService;

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @GetMapping("/all")
    public ResponseEntity<List<tintmeCreativeContent>> getAllContent() {
        return ResponseEntity.ok(creativeService.getAllContent());
    }

    @GetMapping("/type/{contentType}")
    public ResponseEntity<List<tintmeCreativeContent>> getContentByType(
            @PathVariable tintmeCreativeContent.ContentType contentType) {
        return ResponseEntity.ok(creativeService.getContentByType(contentType));
    }

    @GetMapping("/tag/{tag}")
    public ResponseEntity<List<tintmeCreativeContent>> getContentByTag(@PathVariable String tag) {
        return ResponseEntity.ok(creativeService.getContentByTag(tag));
    }

    @GetMapping("/my-content")
    public ResponseEntity<List<tintmeCreativeContent>> getMyContent(Principal principal) {
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return ResponseEntity.ok(creativeService.getUserContent(user));
    }

    @PostMapping("/create")
    public ResponseEntity<tintmeCreativeContent> createContent(
            Principal principal,
            @RequestBody Map<String, Object> request) {
        
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        String title = (String) request.get("title");
        String description = (String) request.get("description");
        tintmeCreativeContent.ContentType contentType = 
                tintmeCreativeContent.ContentType.valueOf((String) request.get("contentType"));
        String fileUrl = (String) request.get("fileUrl");
        String textContent = (String) request.get("textContent");
        
        @SuppressWarnings("unchecked")
        List<String> tagList = (List<String>) request.get("tags");
        Set<String> tags = tagList != null ? new HashSet<>(tagList) : new HashSet<>();
        
        tintmeCreativeContent content = creativeService.createContent(
                user, title, description, contentType, fileUrl, textContent, tags);
        
        return ResponseEntity.ok(content);
    }

    @PostMapping("/{id}/heart")
    public ResponseEntity<tintmeCreativeContent> addHeart(@PathVariable Long id) {
        return ResponseEntity.ok(creativeService.addHeart(id));
    }

    @PostMapping("/{id}/star")
    public ResponseEntity<tintmeCreativeContent> addStar(@PathVariable Long id) {
        return ResponseEntity.ok(creativeService.addStar(id));
    }

    @PostMapping("/{id}/color-reaction")
    public ResponseEntity<tintmeCreativeContent> addColorReaction(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {
        
        String color = request.get("color");
        return ResponseEntity.ok(creativeService.addColorReaction(id, color));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContent(@PathVariable Long id, Principal principal) {
        tintmeUserApp user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        creativeService.deleteContent(id, user);
        return ResponseEntity.ok().build();
    }
}
