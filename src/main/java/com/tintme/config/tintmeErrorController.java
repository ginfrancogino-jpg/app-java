package com.tintme.config;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
public class tintmeErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpSession session) {
        // Se l'utente non è loggato, reindirizza al login
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        
        // Altrimenti torna alla home
        return "redirect:/";
    }
}
