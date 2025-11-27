package com.example.widgetable;

import com.example.widgetable.model.tintmeWidgetApp;
import com.example.widgetable.repository.tintmeWidgetRepositoryApp;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Runner per inizializzare dati di esempio all'avvio dell'app
 */
@Component
public class tintmeRunnerApp implements CommandLineRunner {

    private final tintmeWidgetRepositoryApp widgetRepository;

    public tintmeRunnerApp(tintmeWidgetRepositoryApp widgetRepository) {
        this.widgetRepository = widgetRepository;
    }

    @Override
    public void run(String... args) throws Exception {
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
