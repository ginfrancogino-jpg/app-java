package com.tintme.desktop;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class HomeDashboardController {
    
    @FXML
    private Label welcomeLabel;
    
    @FXML
    private VBox homeGridView;
    
    @FXML
    private VBox fullscreenView;
    
    @FXML
    private StackPane sectionContainer;
    
    @FXML
    private Button homeButton;
    
    @Autowired
    private ApplicationContext applicationContext;
    
    public void setUsername(String username) {
        if (welcomeLabel != null) {
            welcomeLabel.setText("✨ Benvenuto, " + username + "! ✨");
        }
    }
    
    @FXML
    private void returnToHome() {
        // Nascondi la vista fullscreen e mostra la griglia home
        if (fullscreenView != null) {
            fullscreenView.setVisible(false);
            fullscreenView.setManaged(false);
        }
        if (homeGridView != null) {
            homeGridView.setVisible(true);
            homeGridView.setManaged(true);
        }
        // Pulisci il container
        if (sectionContainer != null) {
            sectionContainer.getChildren().clear();
        }
    }
    
    private void openFullscreenSection(String fxmlPath) {
        try {
            // Carica la vista FXML della sezione
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            if (applicationContext != null) {
                loader.setControllerFactory(applicationContext::getBean);
            }
            Parent sectionView = loader.load();
            
            // Nascondi la griglia home e mostra la vista fullscreen
            if (homeGridView != null) {
                homeGridView.setVisible(false);
                homeGridView.setManaged(false);
            }
            if (fullscreenView != null) {
                fullscreenView.setVisible(true);
                fullscreenView.setManaged(true);
            }
            
            // Inserisci la vista della sezione nel container
            if (sectionContainer != null) {
                sectionContainer.getChildren().clear();
                sectionContainer.getChildren().add(sectionView);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("❌ Errore nel caricamento della sezione: " + fxmlPath);
        }
    }
    
    @FXML
    private void openDashboard(MouseEvent event) {
        openFullscreenSection("/fxml/main.fxml");
    }
    
    @FXML
    private void openChat(MouseEvent event) {
        openFullscreenSection("/fxml/public-chat-futuristic.fxml");
    }
    
    @FXML
    private void openPrivateChat(MouseEvent event) {
        openFullscreenSection("/fxml/private-chat.fxml");
    }
    
    @FXML
    private void openVulnerability(MouseEvent event) {
        openFullscreenSection("/fxml/vulnerability.fxml");
    }
    
    @FXML
    private void openCreative(MouseEvent event) {
        openFullscreenSection("/fxml/creative.fxml");
    }
    
    @FXML
    private void openKindness(MouseEvent event) {
        openFullscreenSection("/fxml/kindness.fxml");
    }
    
    @FXML
    private void openChallenges(MouseEvent event) {
        openFullscreenSection("/fxml/challenges.fxml");
    }
    
    @FXML
    private void openQuiz(MouseEvent event) {
        openFullscreenSection("/fxml/quiz.fxml");
    }
    
    @FXML
    private void openLeaderboard(MouseEvent event) {
        openFullscreenSection("/fxml/leaderboard-futuristic.fxml");
    }
    
    @FXML
    private void openSocial(MouseEvent event) {
        openFullscreenSection("/fxml/social.fxml");
    }
    
    @FXML
    private void openWidgets(MouseEvent event) {
        openFullscreenSection("/fxml/widget-gallery-futuristic.fxml");
    }
    
    @FXML
    private void openCalls(MouseEvent event) {
        openFullscreenSection("/fxml/calls.fxml");
    }
    
    @FXML
    private void openSettings(MouseEvent event) {
        openFullscreenSection("/fxml/settings.fxml");
    }
}
