package com.example.widgetable;

import com.example.widgetable.model.tintmeUserApp;
import com.example.widgetable.repository.tintmeUserRepositoryApp;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class tintmeApp {
    public static void main(String[] args) {
        SpringApplication.run(tintmeApp.class, args);
    }
    
    @Bean
    public CommandLineRunner initUser(tintmeUserRepositoryApp userRepository) {
        return args -> {
            if (!userRepository.findByUsername("gabriele").isPresent()) {
                userRepository.save(new tintmeUserApp("gabriele", "2369"));
                System.out.println("✅ Utente predefinito creato: username='gabriele', password='2369'");
            }
        };
    }
}