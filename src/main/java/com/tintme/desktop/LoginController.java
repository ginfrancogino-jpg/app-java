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
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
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
    private TextField emailField;
    
    @FXML
    private PasswordField confirmPasswordField;
    
    @FXML
    private VBox emailContainer;
    
    @FXML
    private VBox confirmPasswordContainer;
    
    @FXML
    private Button loginButton;
    
    @FXML
    private Button registerButton;
    
    @FXML
    private CheckBox rememberMeCheckBox;
    
    private boolean isRegisterMode = false;
    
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
    
    @Autowired
    private ApplicationContext applicationContext;
    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    private Stage primaryStage;
    
    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
        // Aggiungi icona alla finestra di login
        try {
            var iconUrl = getClass().getResourceAsStream("/images/tintme-logo.png");
            if (iconUrl != null) {
                stage.getIcons().add(new javafx.scene.image.Image(iconUrl));
            }
        } catch (Exception e) {
            System.err.println("⚠️ Impossibile caricare l'icona: " + e.getMessage());
        }
    }
    
    @FXML
    public void initialize() {
        loginButton.setOnAction(event -> handleLogin());
        registerButton.setOnAction(event -> toggleMode());
        
        // Verifica se c'è una sessione salvata e effettua auto-login
        Platform.runLater(this::attemptAutoLogin);
    }
    
    /**
     * Toggle tra modalità login e registrazione
     */
    private void toggleMode() {
        isRegisterMode = !isRegisterMode;
        
        if (isRegisterMode) {
            // Mostra campi registrazione
            emailContainer.setVisible(true);
            emailContainer.setManaged(true);
            confirmPasswordContainer.setVisible(true);
            confirmPasswordContainer.setManaged(true);
            loginButton.setText("Indietro");
            registerButton.setText("Crea Account");
            registerButton.setOnAction(event -> handleRegister());
            rememberMeCheckBox.setVisible(false);
            rememberMeCheckBox.setManaged(false);
        } else {
            // Mostra campi login
            emailContainer.setVisible(false);
            emailContainer.setManaged(false);
            confirmPasswordContainer.setVisible(false);
            confirmPasswordContainer.setManaged(false);
            loginButton.setText("Login");
            registerButton.setText("Registrati");
            loginButton.setOnAction(event -> handleLogin());
            registerButton.setOnAction(event -> toggleMode());
            rememberMeCheckBox.setVisible(true);
            rememberMeCheckBox.setManaged(true);
        }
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
        String email = emailField.getText().trim();
        String confirmPassword = confirmPasswordField.getText();
        
        // Validazione campi obbligatori
        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Errore", "Tutti i campi sono obbligatori per la registrazione", Alert.AlertType.ERROR);
            return;
        }
        
        // Validazione email
        if (!isValidEmail(email)) {
            showAlert("Errore", "Inserisci un indirizzo email valido", Alert.AlertType.ERROR);
            return;
        }
        
        // Controllo password match
        if (!password.equals(confirmPassword)) {
            showAlert("Errore", "Le password non corrispondono", Alert.AlertType.ERROR);
            return;
        }
        
        // Controllo lunghezza minima password
        if (password.length() < 6) {
            showAlert("Errore", "La password deve essere di almeno 6 caratteri", Alert.AlertType.ERROR);
            return;
        }
        
        if (userRepository.findByUsername(username) != null) {
            showAlert("Errore", "Username già esistente", Alert.AlertType.ERROR);
            return;
        }
        
        // Controllo email esistente
        if (userRepository.findByEmail(email).isPresent()) {
            showAlert("Errore", "Email già registrata", Alert.AlertType.ERROR);
            return;
        }
        
        tintmeUserApp newUser = new tintmeUserApp();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        userRepository.save(newUser);
        
        showAlert("Successo", "Registrazione completata! Ora puoi effettuare il login.", Alert.AlertType.INFORMATION);
        
        // Torna alla modalità login
        toggleMode();
        usernameField.clear();
        passwordField.clear();
        emailField.clear();
        confirmPasswordField.clear();
    }
    
    /**
     * Valida formato email
     */
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    private void openMainWindow(tintmeUserApp user) {
        try {
            // Carica la nuova interfaccia moderna
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/modern-home.fxml"));
            loader.setControllerFactory(applicationContext::getBean);
            Parent root = loader.load();
            
            // Ottieni il controller e imposta l'utente
            ModernHomeController modernController = loader.getController();
            modernController.setUsername(user.getUsername());
            modernController.setUserRole(user.getRole()); // Mostra card admin se è ADMIN
            
            // Usa il primaryStage passato dal DesktopLauncher
            if (primaryStage == null && loginButton != null && loginButton.getScene() != null) {
                primaryStage = (Stage) loginButton.getScene().getWindow();
            }
            
            if (primaryStage != null) {
                Scene scene = new Scene(root, 1400, 900);
                // Carica il CSS moderno
                var cssUrl = getClass().getResource("/css/modern-theme.css");
                if (cssUrl != null) {
                    scene.getStylesheets().add(cssUrl.toExternalForm());
                }
                primaryStage.setScene(scene);
                primaryStage.setTitle("✨ TINTME - " + user.getUsername());
                
                // Aggiungi icona alla finestra
                try {
                    var iconUrl = getClass().getResourceAsStream("/images/tintme-logo.png");
                    if (iconUrl != null) {
                        primaryStage.getIcons().add(new javafx.scene.image.Image(iconUrl));
                    }
                } catch (Exception ex) {
                    System.err.println("⚠️ Impossibile caricare l'icona: " + ex.getMessage());
                }
                
                primaryStage.centerOnScreen();
                
                System.out.println("✅ Interfaccia moderna caricata per utente: " + user.getUsername());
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
