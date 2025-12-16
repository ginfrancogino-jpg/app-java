package com.tintme.controller;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Optional;

@Controller
public class tintmeLoginControllerApp {
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    @GetMapping("/login")
    public String loginPage(HttpSession session, Model model) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        return "tintme-login";
    }
    
    @PostMapping("/login")
    public String login(@RequestParam String username, 
                       @RequestParam String password, 
                       HttpSession session, 
                       Model model) {
        Optional<tintmeUserApp> user = userRepository.findByUsername(username);
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        if (user.isPresent() && encoder.matches(password, user.get().getPassword())) {
            session.setAttribute("user", user.get());
            return "redirect:/";
        }
        
        model.addAttribute("error", "Username o password non validi");
        return "tintme-login";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    
    @GetMapping("/register")
    public String registerPage(HttpSession session, Model model) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        return "tintme-register";
    }
    
    @PostMapping("/register")
    public String register(@RequestParam String username, 
                          @RequestParam String email,
                          @RequestParam String password,
                          @RequestParam String confirmPassword,
                          @RequestParam(required = false) String inviteCode,
                          HttpSession session, 
                          Model model) {
        
        // Validazione email
        if (email == null || email.trim().isEmpty()) {
            model.addAttribute("error", "L'email è obbligatoria");
            return "tintme-register";
        }
        
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            model.addAttribute("error", "Formato email non valido");
            return "tintme-register";
        }
        
        // Validazione username
        if (username == null || username.trim().isEmpty()) {
            model.addAttribute("error", "L'username è obbligatorio");
            return "tintme-register";
        }
        
        // Validazione password
        if (password == null || password.length() < 6) {
            model.addAttribute("error", "La password deve essere di almeno 6 caratteri");
            return "tintme-register";
        }
        
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Le password non coincidono");
            return "tintme-register";
        }
        
        // Verifica username univoco
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username già in uso");
            return "tintme-register";
        }
        
        // Verifica email univoca
        if (userRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "Email già registrata");
            return "tintme-register";
        }
        
        // Crea nuovo utente
        tintmeUserApp newUser = new tintmeUserApp();
        newUser.setUsername(username);
        newUser.setEmail(email);
        
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        newUser.setPassword(encoder.encode(password));
        
        newUser.setRole("USER"); // Ruolo di default
        newUser.setInviteCode(inviteCode != null ? inviteCode : "");
        newUser.setExperiencePoints(0);
        newUser.setLevel(1);
        
        // Salva l'utente
        userRepository.save(newUser);
        
        // Login automatico
        session.setAttribute("user", newUser);
        
        return "redirect:/";
    }
}
