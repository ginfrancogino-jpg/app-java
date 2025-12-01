/*
 * Copyright © 2025 Gabriele. All Rights Reserved.
 * 
 * TINTME™ Application
 * Proprietary and Confidential
 * 
 * This software is the proprietary information of Gabriele.
 * Unauthorized copying, distribution, modification, or use of this software,
 * via any medium, is strictly prohibited without prior written permission.
 * 
 * Licensed under: Proprietary License Agreement
 * Domain: https://www.tintme.com
 * Contact: gabriele@tintme.com
 * 
 * NOTICE: This code is protected by copyright law and international treaties.
 * Unauthorized reproduction or distribution may result in severe civil and
 * criminal penalties, and will be prosecuted to the maximum extent possible.
 */

package com.tintme;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import javafx.application.Application;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import java.util.Optional;

@SpringBootApplication
public class tintmeApp {
    
    private static ConfigurableApplicationContext context;
    
    public static void main(String[] args) {
        // Avvia Spring Boot e salva il contesto
        context = SpringApplication.run(tintmeApp.class, args);
        
        // Esponi il contesto al Desktop Launcher
        DesktopLauncher.setSpringContext(context);
        
        // Avvia l'interfaccia desktop JavaFX in un thread separato
        new Thread(() -> {
            Application.launch(DesktopLauncher.class, args);
        }).start();
    }
    
    @Bean
    public CommandLineRunner initUser(tintmeUserRepositoryApp userRepository) {
        return args -> {
            Optional<tintmeUserApp> existingUser = userRepository.findByUsername("gabriele");
            if (!existingUser.isPresent()) {
                // Crea nuovo utente amministratore
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                String hash = encoder.encode("2369");
                tintmeUserApp u = new tintmeUserApp("gabriele", hash);
                u.setRole("ADMIN");
                userRepository.save(u);
                System.out.println("✅ Utente amministratore creato: username='gabriele'");
            } else {
                // Assicura che gabriele sia sempre ADMIN
                tintmeUserApp u = existingUser.get();
                if (!"ADMIN".equals(u.getRole())) {
                    u.setRole("ADMIN");
                    userRepository.save(u);
                    System.out.println("✅ Utente 'gabriele' promosso ad ADMIN");
                } else {
                    System.out.println("✅ Utente amministratore 'gabriele' già presente");
                }
            }
        };
    }
}