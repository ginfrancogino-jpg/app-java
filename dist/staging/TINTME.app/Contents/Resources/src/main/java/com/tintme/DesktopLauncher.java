package com.tintme;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.context.ConfigurableApplicationContext;

public class DesktopLauncher extends Application {
    
    private static ConfigurableApplicationContext springContext;
    
    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            // Connetti al contesto Spring esistente
            if (springContext == null) {
                // Se non c'è un contesto, mostra errore
                System.err.println("❌ ERRORE: Server Spring Boot non in esecuzione!");
                System.err.println("💡 Avvia prima il server con: mvn spring-boot:run");
                Platform.exit();
                return;
            }
            
            // Carica la schermata di login
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            loader.setControllerFactory(springContext::getBean);
            
            Parent rootNode = loader.load();
            
            // Passa il riferimento allo stage al controller
            var controller = loader.getController();
            if (controller instanceof com.tintme.desktop.LoginController) {
                ((com.tintme.desktop.LoginController) controller).setPrimaryStage(primaryStage);
            }
            
            Scene scene = new Scene(rootNode, 900, 650);
            // Aggiungi CSS se disponibile
            var cssUrl = getClass().getResource("/css/style.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }
            
            primaryStage.setTitle("TINTME™ - Desktop Application");
            primaryStage.setScene(scene);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(600);
            
            primaryStage.setOnCloseRequest(event -> {
                Platform.exit();
            });
            
            primaryStage.show();
            
            System.out.println("🖥️ TINTME Desktop App avviata!");
            
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("❌ Errore nell'avvio dell'applicazione desktop");
        }
    }
    
    public static void setSpringContext(ConfigurableApplicationContext context) {
        springContext = context;
    }
    
    public static void main(String[] args) {
        // Verifica che il server sia in esecuzione
        System.out.println("🚀 Avvio TINTME Desktop Client...");
        System.out.println("📡 Connessione al server su http://localhost:8080");
        
        launch(args);
    }
}
