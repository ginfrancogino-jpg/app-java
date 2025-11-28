package com.example.widgetable.controller;

import com.example.widgetable.model.tintmeUserApp;
import com.example.widgetable.repository.tintmeUserRepositoryApp;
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
}
