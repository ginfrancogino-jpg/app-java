package com.tintme.desktop;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

@Component
public class ModernHomeController {
    
    @FXML
    private VBox homeView;
    
    @FXML
    private BorderPane sectionView;
    
    @FXML
    private TextField searchField;
    
    @FXML
    private Label userLabel;
    
    @FXML
    private Label sectionTitle;
    
    @FXML
    private Button backButton;
    
    @FXML
    private StackPane sectionContent;
    
    @FXML
    private GridPane foldersGrid;
    
    @FXML
    private VBox adminCard;
    
    @Autowired
    private ApplicationContext applicationContext;
    
    private String currentUserRole = "USER"; // Di default
    
    public void initialize() {
        // Aggiungi animazione di entrata alle cartelle
        if (foldersGrid != null) {
            animateGridEntrance();
        }
        
        // Nascondi la card admin di default
        if (adminCard != null) {
            adminCard.setVisible(false);
            adminCard.setManaged(false);
        }
    }
    
    public void setUsername(String username) {
        if (userLabel != null) {
            userLabel.setText("👤 " + username);
        }
    }
    
    /**
     * Imposta il ruolo dell'utente e mostra/nasconde la card admin
     */
    public void setUserRole(String role) {
        this.currentUserRole = role;
        if (adminCard != null) {
            boolean isAdmin = "ADMIN".equalsIgnoreCase(role);
            adminCard.setVisible(isAdmin);
            adminCard.setManaged(isAdmin);
        }
    }
    
    /**
     * Anima l'entrata delle cartelle con effetto stagger
     */
    private void animateGridEntrance() {
        foldersGrid.getChildren().forEach(node -> {
            node.setOpacity(0);
            node.setScaleX(0.8);
            node.setScaleY(0.8);
            
            FadeTransition fade = new FadeTransition(Duration.millis(400), node);
            fade.setToValue(1.0);
            
            ScaleTransition scale = new ScaleTransition(Duration.millis(400), node);
            scale.setToX(1.0);
            scale.setToY(1.0);
            
            int index = foldersGrid.getChildren().indexOf(node);
            fade.setDelay(Duration.millis(index * 50));
            scale.setDelay(Duration.millis(index * 50));
            
            fade.play();
            scale.play();
        });
    }
    
    /**
     * Apre una sezione con animazione
     */
    private void openSection(String sectionName, String fxmlPath) {
        try {
            // Carica il contenuto della sezione
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            if (applicationContext != null) {
                loader.setControllerFactory(applicationContext::getBean);
            }
            Parent content = loader.load();
            
            // Imposta il titolo
            sectionTitle.setText(sectionName);
            
            // Transizione dalla home alla sezione
            FadeTransition fadeOutHome = new FadeTransition(Duration.millis(300), homeView);
            fadeOutHome.setFromValue(1.0);
            fadeOutHome.setToValue(0.0);
            fadeOutHome.setOnFinished(e -> {
                homeView.setVisible(false);
                homeView.setManaged(false);
                
                // Mostra la vista sezione
                sectionView.setVisible(true);
                sectionView.setManaged(true);
                sectionContent.getChildren().clear();
                sectionContent.getChildren().add(content);
                
                // Anima l'entrata della sezione
                sectionView.setOpacity(0);
                TranslateTransition slide = new TranslateTransition(Duration.millis(400), sectionView);
                slide.setFromX(50);
                slide.setToX(0);
                
                FadeTransition fadeIn = new FadeTransition(Duration.millis(400), sectionView);
                fadeIn.setToValue(1.0);
                
                slide.play();
                fadeIn.play();
            });
            
            fadeOutHome.play();
            
        } catch (Exception e) {
            e.printStackTrace();
            showError("Errore nel caricamento della sezione: " + sectionName);
        }
    }
    
    /**
     * Torna alla home con animazione
     */
    @FXML
    private void returnHome() {
        // Anima l'uscita della sezione
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), sectionView);
        fadeOut.setToValue(0);
        
        TranslateTransition slide = new TranslateTransition(Duration.millis(300), sectionView);
        slide.setToX(50);
        
        fadeOut.setOnFinished(e -> {
            sectionView.setVisible(false);
            sectionView.setManaged(false);
            sectionContent.getChildren().clear();
            
            // Mostra la home
            homeView.setVisible(true);
            homeView.setManaged(true);
            homeView.setOpacity(0);
            
            FadeTransition fadeInHome = new FadeTransition(Duration.millis(400), homeView);
            fadeInHome.setToValue(1.0);
            fadeInHome.play();
            
            // Rianima le cartelle
            animateGridEntrance();
        });
        
        fadeOut.play();
        slide.play();
    }
    
    /**
     * Apre una sezione web con WebView
     */
    private void openWebSection(String sectionName, String url) {
        try {
            // Crea un WebView per visualizzare contenuto HTML
            javafx.scene.web.WebView webView = new javafx.scene.web.WebView();
            webView.getEngine().load(url);
            
            // Imposta il titolo
            sectionTitle.setText(sectionName);
            
            // Transizione dalla home alla sezione
            FadeTransition fadeOutHome = new FadeTransition(Duration.millis(300), homeView);
            fadeOutHome.setFromValue(1.0);
            fadeOutHome.setToValue(0.0);
            fadeOutHome.setOnFinished(e -> {
                homeView.setVisible(false);
                homeView.setManaged(false);
                
                // Mostra la vista sezione
                sectionView.setVisible(true);
                sectionView.setManaged(true);
                sectionContent.getChildren().clear();
                sectionContent.getChildren().add(webView);
                
                // Anima l'entrata della sezione
                sectionView.setOpacity(0);
                TranslateTransition slide = new TranslateTransition(Duration.millis(400), sectionView);
                slide.setFromX(50);
                slide.setToX(0);
                
                FadeTransition fadeIn = new FadeTransition(Duration.millis(400), sectionView);
                fadeIn.setToValue(1.0);
                
                slide.play();
                fadeIn.play();
            });
            
            fadeOutHome.play();
            
        } catch (Exception e) {
            e.printStackTrace();
            showError("Errore nel caricamento della sezione: " + sectionName);
        }
    }
    
    // === SEZIONI ===
    
    @FXML
    private void openDashboard(MouseEvent event) {
        openWebSection("📊 Dashboard", "http://localhost:8080/dashboard");
    }
    
    @FXML
    private void openChat(MouseEvent event) {
        openSection("💬 Chat Pubblica", "/fxml/public-chat-futuristic.fxml");
    }
    
    @FXML
    private void openPrivateChat(MouseEvent event) {
        openWebSection("🔒 Chat Private", "http://localhost:8080/private");
    }
    
    @FXML
    private void openVulnerability(MouseEvent event) {
        openWebSection("💜 Spazio Autentico", "http://localhost:8080/vulnerability");
    }
    
    @FXML
    private void openCreative(MouseEvent event) {
        openWebSection("🎨 Creative Studio", "http://localhost:8080/creative");
    }
    
    @FXML
    private void openKindness(MouseEvent event) {
        openWebSection("💝 Muro Gentilezza", "http://localhost:8080/kindness");
    }
    
    @FXML
    private void openChallenges(MouseEvent event) {
        openWebSection("🏆 Sfide", "http://localhost:8080/challenges");
    }
    
    @FXML
    private void openQuiz(MouseEvent event) {
        openSection("🎓 Quiz", "/fxml/quiz.fxml");
    }
    
    @FXML
    private void openLeaderboard(MouseEvent event) {
        openWebSection("🥇 Classifica", "http://localhost:8080/leaderboard");
    }
    
    @FXML
    private void openSocial(MouseEvent event) {
        openWebSection("👥 Social", "http://localhost:8080/social");
    }
    
    @FXML
    private void openWidgets(MouseEvent event) {
        openWebSection("🎁 Widget Gallery", "http://localhost:8080/widgets");
    }
    
    @FXML
    private void openSettings(MouseEvent event) {
        openSection("⚙️ Impostazioni", "/fxml/settings.fxml");
    }
    
    @FXML
    private void openCredits(MouseEvent event) {
        openWebSection("⭐ Crediti", "http://localhost:8080/credits");
    }
    
    @FXML
    private void openAdminPanel(MouseEvent event) {
        openWebSection("👑 Gestione Utenti", "http://localhost:8080/admin/users");
    }
    
    @FXML
    private void openBugReport(MouseEvent event) {
        openWebSection("🐛 Segnala Bug", "http://localhost:8080/support/report");
    }
    
    // === FOOTER ACTIONS ===
    
    @FXML
    private void showInfo() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Info TINTME");
        alert.setHeaderText("TINTME™ Desktop App");
        alert.setContentText("Version 1.0.0\n© 2025 Gabriele. All Rights Reserved.\n\nUna piattaforma per connettere, condividere e crescere insieme.");
        alert.showAndWait();
    }
    
    @FXML
    private void showNotifications() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Notifiche");
        alert.setHeaderText("Nessuna nuova notifica");
        alert.setContentText("Sei aggiornato con tutte le attività!");
        alert.showAndWait();
    }
    
    @FXML
    private void logout() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Conferma Logout");
        confirm.setHeaderText("Vuoi uscire?");
        confirm.setContentText("Dovrai effettuare nuovamente il login.");
        
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                // Chiudi l'applicazione o torna al login
                System.exit(0);
            }
        });
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Errore");
        alert.setHeaderText("Si è verificato un errore");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
