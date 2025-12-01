package com.tintme.desktop;

import com.tintme.model.tintmeUserApp;
import com.tintme.service.tintmeChatServiceApp;
import com.tintme.service.tintmeWidgetServiceApp;
import com.tintme.service.tintmePrivateChatService;
import com.tintme.service.tintmeModerationService;
import com.tintme.util.SessionManager;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import com.tintme.repository.tintmeUserRepositoryApp;

@Component
public class LoginController {
    
    @FXML
    private TextField usernameField;
    
    @FXML
    private PasswordField passwordField;
    
    @FXML
    private Button loginButton;
    
    @FXML
    private Button registerButton;
    
    @FXML
    private CheckBox rememberMeCheckBox;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    @Autowired
    private tintmeChatServiceApp chatService;
    
    @Autowired
    private tintmeWidgetServiceApp widgetService;
    
    @Autowired
    private tintmePrivateChatService privateChatService;
    
    @Autowired
    private tintmeModerationService moderationService;
    
    @Autowired
    private com.tintme.repository.tintmeUserRepositoryApp userRepositoryForControllers;
    
    @Autowired
    private com.tintme.service.tintmeCallService callService;
    
    @Autowired
    private com.tintme.service.tintmeSocialService socialService;
    
    @Autowired
    private com.tintme.service.tintmeStoryService storyService;
    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    private Stage primaryStage;
    
    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }
    
    @FXML
    public void initialize() {
        loginButton.setOnAction(event -> handleLogin());
        registerButton.setOnAction(event -> handleRegister());
        
        // Verifica se c'è una sessione salvata e effettua auto-login
        Platform.runLater(this::attemptAutoLogin);
    }
    
    /**
     * Tenta l'auto-login se c'è una sessione salvata
     */
    private void attemptAutoLogin() {
        String[] credentials = SessionManager.loadSession();
        if (credentials != null && credentials.length == 2) {
            String savedUsername = credentials[0];
            String savedPassword = credentials[1];
            
            // Tenta il login automatico
            userRepository.findByUsername(savedUsername).ifPresent(user -> {
                if (passwordEncoder.matches(savedPassword, user.getPassword())) {
                    System.out.println("✅ Auto-login effettuato per utente: " + savedUsername);
                    // Aggiorna timestamp della sessione
                    SessionManager.refreshSession();
                    openMainWindow(user);
                } else {
                    // Password non valida, cancella sessione
                    SessionManager.clearSession();
                }
            });
        }
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Errore", "Username e password sono obbligatori", Alert.AlertType.ERROR);
            return;
        }
        
        userRepository.findByUsername(username).ifPresentOrElse(
            user -> {
                if (passwordEncoder.matches(password, user.getPassword())) {
                    // Salva la sessione se "Ricordami" è selezionato
                    boolean rememberMe = rememberMeCheckBox.isSelected();
                    SessionManager.saveSession(username, password, rememberMe);
                    
                    if (rememberMe) {
                        System.out.println("✅ Sessione salvata per utente: " + username);
                    }
                    
                    openMainWindow(user);
                } else {
                    showAlert("Errore", "Username o password non validi", Alert.AlertType.ERROR);
                }
            },
            () -> showAlert("Errore", "Username o password non validi", Alert.AlertType.ERROR)
        );
    }
    
    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Errore", "Username e password sono obbligatori", Alert.AlertType.ERROR);
            return;
        }
        
        if (userRepository.findByUsername(username) != null) {
            showAlert("Errore", "Username già esistente", Alert.AlertType.ERROR);
            return;
        }
        
        tintmeUserApp newUser = new tintmeUserApp();
        newUser.setUsername(username);
        newUser.setPassword(passwordEncoder.encode(password));
        userRepository.save(newUser);
        
        showAlert("Successo", "Registrazione completata! Ora puoi effettuare il login.", Alert.AlertType.INFORMATION);
        passwordField.clear();
    }
    
    private void openMainWindow(tintmeUserApp user) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
            Parent root = loader.load();
            
            MainController mainController = loader.getController();
            mainController.setServices(chatService, widgetService);
            mainController.setCurrentUser(user);
            mainController.setModerationService(moderationService);
            
            // Debug: stampa tutti i controller nel namespace
            System.out.println("=== NAMESPACE KEYS ===");
            loader.getNamespace().forEach((key, value) -> {
                if (value != null) {
                    System.out.println(key + " -> " + value.getClass().getName());
                } else {
                    System.out.println(key + " -> null");
                }
            });
            System.out.println("=====================");
            
            // Get the private chat controller via the fx:id of the include
            Object privateChatPaneController = loader.getNamespace().get("privateChatPaneController");
            if (privateChatPaneController instanceof PrivateChatController) {
                PrivateChatController privateChatController = (PrivateChatController) privateChatPaneController;
                privateChatController.setService(privateChatService);
                privateChatController.setCurrentUser(user);
                privateChatController.setModerationService(moderationService);
                System.out.println("✅ PrivateChatController inizializzato correttamente");
            } else {
                System.err.println("❌ PrivateChatController non trovato nel namespace. Oggetto trovato: " + privateChatPaneController);
            }
            
            // Get the calls controller
            Object callsPaneController = loader.getNamespace().get("callsPaneController");
            if (callsPaneController instanceof CallsController) {
                CallsController callsController = (CallsController) callsPaneController;
                callsController.setServices(userRepositoryForControllers, callService);
                callsController.setCurrentUser(user);
                System.out.println("✅ CallsController inizializzato correttamente");
            }
            
            // Get the social controller
            Object socialPaneController = loader.getNamespace().get("socialPaneController");
            if (socialPaneController instanceof SocialController) {
                SocialController socialController = (SocialController) socialPaneController;
                socialController.setServices(socialService, storyService);
                socialController.setCurrentUser(user);
                System.out.println("✅ SocialController inizializzato correttamente");
            }
            
            // Get the settings controller
            Object settingsPaneController = loader.getNamespace().get("settingsPaneController");
            if (settingsPaneController instanceof SettingsController) {
                SettingsController settingsController = (SettingsController) settingsPaneController;
                settingsController.setCurrentUser(user);
                System.out.println("✅ SettingsController inizializzato correttamente");
            }
            
            // Usa il primaryStage passato dal DesktopLauncher
            if (primaryStage == null && loginButton != null && loginButton.getScene() != null) {
                primaryStage = (Stage) loginButton.getScene().getWindow();
            }
            
            if (primaryStage != null) {
                Scene scene = new Scene(root, 1000, 700);
                var cssUrl = getClass().getResource("/css/javafx-styles.css");
                if (cssUrl != null) {
                    scene.getStylesheets().add(cssUrl.toExternalForm());
                }
                primaryStage.setScene(scene);
                primaryStage.setTitle("Tintme - " + user.getUsername());
            } else {
                throw new IllegalStateException("Primary stage non disponibile");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Errore", "Impossibile aprire la finestra principale: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }
    
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
