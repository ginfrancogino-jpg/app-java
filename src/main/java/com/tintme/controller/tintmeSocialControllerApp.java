package com.tintme.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * Controller per la sezione Social (disabilitata)
 * Reindirizza tutte le richieste alla dashboard
 */
@Controller
@RequestMapping("/social")
public class tintmeSocialControllerApp {
    
    @GetMapping("")
    public String social(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "redirect:/";
    }
    
    @GetMapping("/profile")
    public String profile(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "redirect:/";
    }
    
    @GetMapping("/create")
    public String create(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        return "redirect:/";
    }
}
