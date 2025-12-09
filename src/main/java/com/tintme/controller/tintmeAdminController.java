package com.tintme.controller;

import com.tintme.service.tintmeDataResetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class tintmeAdminController {
    
    @Autowired
    private tintmeDataResetService resetService;
    
    /**
     * Azzera tutti i livelli e XP degli utenti
     */
    @PostMapping("/reset/levels")
    public ResponseEntity<Map<String, String>> resetLevels() {
        try {
            resetService.resetAllUserLevels();
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Livelli e XP azzerati con successo");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * Elimina tutti i messaggi della chat pubblica
     */
    @DeleteMapping("/reset/messages")
    public ResponseEntity<Map<String, String>> deleteMessages() {
        try {
            resetService.deleteAllPublicMessages();
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Messaggi pubblici eliminati con successo");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    /**
     * Reset completo: azzera tutto
     */
    @PostMapping("/reset/all")
    public ResponseEntity<Map<String, String>> fullReset() {
        try {
            resetService.fullReset();
            Map<String, String> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "Reset completo eseguito con successo");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
