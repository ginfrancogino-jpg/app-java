package com.tintme.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Component
public class tintmeAuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        
        // Log per debug
        System.out.println("🔍 AuthInterceptor - URI: " + uri);
        
        // Percorsi pubblici (accessibili senza login)
        if (uri.equals("/login") || 
            uri.equals("/register") || 
            uri.startsWith("/css/") || 
            uri.startsWith("/js/") || 
            uri.startsWith("/images/") ||
            uri.startsWith("/static/") ||
            uri.startsWith("/webjars/") ||
            uri.startsWith("/api/") ||
            uri.equals("/error") ||
            uri.equals("/favicon.ico")) {
            System.out.println("✅ Percorso pubblico - accesso consentito");
            return true;
        }
        
        // Controlla se l'utente è loggato
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // Non loggato - reindirizza al login
            System.out.println("❌ Utente non loggato - redirect a /login");
            response.sendRedirect("/login");
            return false;
        }
        
        // Loggato - permetti l'accesso
        System.out.println("✅ Utente loggato - accesso consentito");
        return true;
    }
}
