package com.tintme;

import com.tintme.model.tintmeWidgetApp;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeWidgetRepositoryApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Runner per inizializzare dati di esempio all'avvio dell'app
 */
@Component
public class tintmeRunnerApp implements CommandLineRunner {

    private final tintmeWidgetRepositoryApp widgetRepository;
    private final tintmeUserRepositoryApp userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public tintmeRunnerApp(tintmeWidgetRepositoryApp widgetRepository, tintmeUserRepositoryApp userRepository) {
        this.widgetRepository = widgetRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Crea utente predefinito se non esiste
        if (userRepository.findByUsername("gabriele").isEmpty()) {
            tintmeUserApp user = new tintmeUserApp();
            user.setUsername("gabriele");
            user.setEmail("gabriele@tintme.com");
            user.setPassword(passwordEncoder.encode("23689"));
            userRepository.save(user);
            System.out.println("\n✅ Utente predefinito creato: username='gabriele', email='gabriele@tintme.com', password='23689'");
        }
        
        // Carica alcuni widget di esempio se il database è vuoto
        if (widgetRepository.count() == 0) {
            widgetRepository.save(new tintmeWidgetApp("Widget 1", "Un widget di esempio"));
            widgetRepository.save(new tintmeWidgetApp("Widget 2", "Un altro widget di esempio"));
            widgetRepository.save(new tintmeWidgetApp("Widget 3", "Terzo widget di esempio"));
            System.out.println("\n✅ App tintme avviata con successo!");
            System.out.println("📍 Accedi a: http://localhost:8080/");
            System.out.println("💬 Chat: http://localhost:8080/chat");
            System.out.println("🎯 Widget: http://localhost:8080/widgets");
            System.out.println("🏆 Crediti: http://localhost:8080/credits");
            System.out.println("📊 Database H2: http://localhost:8080/h2-console\n");
        }
    }
}
