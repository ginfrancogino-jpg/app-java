package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class tintmeAdminUserController {

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    /**
     * Pagina gestione utenti (solo per ADMIN)
     */
    @GetMapping("/users")
    public String manageUsers(HttpSession session, Model model) {
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            return "redirect:/login";
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        if (!"ADMIN".equals(currentUser.getRole())) {
            return "redirect:/";
        }
        
        List<tintmeUserApp> allUsers = userRepository.findAll();
        model.addAttribute("users", allUsers);
        model.addAttribute("currentUser", currentUser);
        
        return "tintme-admin-users";
    }
    
    /**
     * API REST per cambiare il ruolo di un utente
     */
    @PostMapping("/users/{userId}/role")
    @ResponseBody
    public Map<String, Object> changeUserRole(
            @PathVariable Long userId,
            @RequestParam String newRole,
            HttpSession session) {
        
        Map<String, Object> response = new HashMap<>();
        
        // Verifica che l'utente corrente sia ADMIN
        Object userObj = session.getAttribute("user");
        if (userObj == null) {
            response.put("success", false);
            response.put("message", "Non autenticato");
            return response;
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        if (!"ADMIN".equals(currentUser.getRole())) {
            response.put("success", false);
            response.put("message", "Permessi insufficienti");
            return response;
        }
        
        // Verifica che il nuovo ruolo sia valido
        if (!isValidRole(newRole)) {
            response.put("success", false);
            response.put("message", "Ruolo non valido");
            return response;
        }
        
        // Trova l'utente target
        Optional<tintmeUserApp> targetUserOpt = userRepository.findById(userId);
        if (!targetUserOpt.isPresent()) {
            response.put("success", false);
            response.put("message", "Utente non trovato");
            return response;
        }
        
        tintmeUserApp targetUser = targetUserOpt.get();
        
        // Non permettere di modificare il proprio ruolo
        if (targetUser.getId().equals(currentUser.getId())) {
            response.put("success", false);
            response.put("message", "Non puoi modificare il tuo stesso ruolo");
            return response;
        }
        
        // Cambia il ruolo
        String oldRole = targetUser.getRole();
        targetUser.setRole(newRole);
        userRepository.save(targetUser);
        
        response.put("success", true);
        response.put("message", "Ruolo aggiornato con successo");
        response.put("oldRole", oldRole);
        response.put("newRole", newRole);
        response.put("username", targetUser.getUsername());
        
        return response;
    }
    
    /**
     * API REST per eliminare un utente
     */
    @DeleteMapping("/users/{userId}")
    @ResponseBody
    public Map<String, Object> deleteUser(@PathVariable Long userId, HttpSession session) {
        Map<String, Object> response = new HashMap<>();
        
        Object userObj = session.getAttribute("user");
        if (userObj == null || !"ADMIN".equals(((tintmeUserApp) userObj).getRole())) {
            response.put("success", false);
            response.put("message", "Permessi insufficienti");
            return response;
        }
        
        tintmeUserApp currentUser = (tintmeUserApp) userObj;
        
        Optional<tintmeUserApp> targetUserOpt = userRepository.findById(userId);
        if (!targetUserOpt.isPresent()) {
            response.put("success", false);
            response.put("message", "Utente non trovato");
            return response;
        }
        
        tintmeUserApp targetUser = targetUserOpt.get();
        
        // Non permettere di eliminare se stesso
        if (targetUser.getId().equals(currentUser.getId())) {
            response.put("success", false);
            response.put("message", "Non puoi eliminare il tuo stesso account da qui");
            return response;
        }
        
        userRepository.delete(targetUser);
        
        response.put("success", true);
        response.put("message", "Utente eliminato con successo");
        
        return response;
    }
    
    /**
     * Verifica se il ruolo è valido
     */
    private boolean isValidRole(String role) {
        return "USER".equals(role) || 
               "ADMIN".equals(role) || 
               "BETA_TESTER".equals(role) || 
               "MODERATOR".equals(role);
    }
}
