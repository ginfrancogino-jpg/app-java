package com.tintme.desktop;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

@Component
public class SettingsController {
    
    @FXML private ImageView profileImageView;
    @FXML private Label usernameLabel;
    @FXML private TextArea bioTextArea;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private Label emailVerifiedLabel;
    @FXML private Label phoneVerifiedLabel;
    @FXML private Button changeProfileImageButton;
    @FXML private Button saveProfileButton;
    @FXML private Button verifyEmailButton;
    @FXML private Button verifyPhoneButton;
    @FXML private ToggleButton themeToggle;
    @FXML private PasswordField currentPasswordField;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Button changePasswordButton;
    @FXML private Label createdAtLabel;
    @FXML private Label lastLoginLabel;
    @FXML private Label roleLabel;
    @FXML private Button deleteAccountButton;
    @FXML private VBox lightThemeBox;
    @FXML private VBox darkThemeBox;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    private tintmeUserApp currentUser;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private Stage stage;
    
    private static final String PROFILE_IMAGES_DIR = System.getProperty("user.home") + "/.tintme/profile_images/";
    
    @FXML
    public void initialize() {
        // Crea directory per immagini profilo se non esiste
        createProfileImagesDirectory();
        
        // Configurazione eventi
        changeProfileImageButton.setOnAction(event -> handleChangeProfileImage());
        saveProfileButton.setOnAction(event -> handleSaveProfile());
        verifyEmailButton.setOnAction(event -> handleVerifyEmail());
        changePasswordButton.setOnAction(event -> handleChangePassword());
        deleteAccountButton.setOnAction(event -> handleDeleteAccount());
        
        // Aggiorna stile tema iniziale
        updateThemeSelection("LIGHT");
    }
    
    public void setCurrentUser(tintmeUserApp user) {
        this.currentUser = user;
        loadUserData();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    private void loadUserData() {
        if (currentUser == null) return;
        
        Platform.runLater(() -> {
            usernameLabel.setText(currentUser.getUsername());
            
            // Bio
            if (currentUser.getBio() != null) {
                bioTextArea.setText(currentUser.getBio());
            }
            
            // Email
            if (currentUser.getEmail() != null) {
                emailField.setText(currentUser.getEmail());
                emailVerifiedLabel.setVisible(currentUser.getEmailVerified());
            }
            
            // Telefono
            if (currentUser.getPhoneNumber() != null) {
                phoneField.setText(currentUser.getPhoneNumber());
                phoneVerifiedLabel.setVisible(currentUser.getPhoneVerified());
            }
            
            // Tema - aggiorna selezione visuale
            String theme = currentUser.getTheme() != null ? currentUser.getTheme() : "LIGHT";
            updateThemeSelection(theme);
            
            // Immagine profilo
            if (currentUser.getProfileImagePath() != null) {
                loadProfileImage(currentUser.getProfileImagePath());
            }
            
            // Informazioni account
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            if (currentUser.getCreatedAt() != null) {
                createdAtLabel.setText(currentUser.getCreatedAt().format(formatter));
            }
            
            if (currentUser.getLastLogin() != null) {
                lastLoginLabel.setText(currentUser.getLastLogin().format(formatter));
            }
            
            roleLabel.setText(currentUser.getRole());
        });
    }
    
    private void handleChangeProfileImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleziona Immagine Profilo");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Immagini", "*.png", "*.jpg", "*.jpeg", "*.gif")
        );
        
        File selectedFile = fileChooser.showOpenDialog(stage);
        
        if (selectedFile != null) {
            try {
                // Copia l'immagine nella directory profili
                String fileName = currentUser.getUsername() + "_" + System.currentTimeMillis() + 
                                 getFileExtension(selectedFile.getName());
                Path destination = Paths.get(PROFILE_IMAGES_DIR + fileName);
                Files.copy(selectedFile.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
                
                // Aggiorna il percorso nel database
                currentUser.setProfileImagePath(destination.toString());
                userRepository.save(currentUser);
                
                // Carica la nuova immagine
                loadProfileImage(destination.toString());
                
                showAlert("Successo", "Immagine profilo aggiornata!", Alert.AlertType.INFORMATION);
                
            } catch (IOException e) {
                showAlert("Errore", "Impossibile caricare l'immagine: " + e.getMessage(), 
                         Alert.AlertType.ERROR);
                e.printStackTrace();
            }
        }
    }
    
    private void loadProfileImage(String imagePath) {
        try {
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                Image image = new Image(imageFile.toURI().toString());
                profileImageView.setImage(image);
            }
        } catch (Exception e) {
            System.err.println("Errore caricamento immagine profilo: " + e.getMessage());
        }
    }
    
    private void handleSaveProfile() {
        // Aggiorna i dati dell'utente
        currentUser.setBio(bioTextArea.getText().trim());
        
        String email = emailField.getText().trim();
        if (!email.isEmpty() && isValidEmail(email)) {
            // Se l'email è cambiata, rimuovi la verifica
            if (!email.equals(currentUser.getEmail())) {
                currentUser.setEmailVerified(false);
                emailVerifiedLabel.setVisible(false);
            }
            currentUser.setEmail(email);
        }
        
        String phone = phoneField.getText().trim();
        if (!phone.isEmpty()) {
            // Se il telefono è cambiato, rimuovi la verifica
            if (!phone.equals(currentUser.getPhoneNumber())) {
                currentUser.setPhoneVerified(false);
                phoneVerifiedLabel.setVisible(false);
            }
            currentUser.setPhoneNumber(phone);
        }
        
        userRepository.save(currentUser);
        showAlert("Successo", "Profilo aggiornato con successo!", Alert.AlertType.INFORMATION);
    }
    
    private void handleVerifyEmail() {
        String email = emailField.getText().trim();
        if (email.isEmpty() || !isValidEmail(email)) {
            showAlert("Errore", "Inserisci un indirizzo email valido", Alert.AlertType.ERROR);
            return;
        }
        
        // Simula invio email di verifica
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Verifica Email");
        alert.setHeaderText("Email di verifica inviata!");
        alert.setContentText("Abbiamo inviato un codice di verifica a:\n" + email + 
                           "\n\nIn una versione completa, riceveresti un codice via email.");
        alert.showAndWait();
        
        // Per demo, marca come verificata
        currentUser.setEmailVerified(true);
        userRepository.save(currentUser);
        emailVerifiedLabel.setVisible(true);
    }
    
    private void handleVerifyPhone() {
        String phone = phoneField.getText().trim();
        if (phone.isEmpty()) {
            showAlert("Errore", "Inserisci un numero di telefono", Alert.AlertType.ERROR);
            return;
        }
        
        // Simula invio SMS di verifica
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Verifica Telefono");
        alert.setHeaderText("SMS di verifica inviato!");
        alert.setContentText("Abbiamo inviato un codice di verifica a:\n" + phone + 
                           "\n\nIn una versione completa, riceveresti un SMS con il codice.");
        alert.showAndWait();
        
        // Per demo, marca come verificato
        currentUser.setPhoneVerified(true);
        userRepository.save(currentUser);
        phoneVerifiedLabel.setVisible(true);
    }
    
    @FXML
    private void selectLightTheme() {
        if (currentUser == null) {
            return;
        }
        currentUser.setTheme("LIGHT");
        userRepository.save(currentUser);
        updateThemeSelection("LIGHT");
        applyLightTheme();
        showAlert("Tema Chiaro", "Il tema chiaro è stato applicato!", Alert.AlertType.INFORMATION);
    }
    
    @FXML
    private void selectDarkTheme() {
        if (currentUser == null) {
            return;
        }
        currentUser.setTheme("DARK");
        userRepository.save(currentUser);
        updateThemeSelection("DARK");
        applyDarkTheme();
        showAlert("Tema Scuro", "Il tema scuro è stato applicato!", Alert.AlertType.INFORMATION);
    }
    
    private void updateThemeSelection(String theme) {
        if ("DARK".equals(theme)) {
            // Tema scuro selezionato
            darkThemeBox.setStyle("-fx-background-color: #2d2d2d; -fx-background-radius: 10; -fx-padding: 20; -fx-cursor: hand; -fx-border-color: #FF6F61; -fx-border-width: 3; -fx-border-radius: 10;");
            lightThemeBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 20; -fx-cursor: hand;");
        } else {
            // Tema chiaro selezionato
            lightThemeBox.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-padding: 20; -fx-cursor: hand; -fx-border-color: #1E3C72; -fx-border-width: 3; -fx-border-radius: 10;");
            darkThemeBox.setStyle("-fx-background-color: #2d2d2d; -fx-background-radius: 10; -fx-padding: 20; -fx-cursor: hand;");
        }
    }
    
    private void handleThemeChange() {
        String newTheme = themeToggle.isSelected() ? "DARK" : "LIGHT";
        currentUser.setTheme(newTheme);
        userRepository.save(currentUser);
        
        if (themeToggle.isSelected()) {
            themeToggle.setText("☀️ Chiaro");
            applyDarkTheme();
        } else {
            themeToggle.setText("🌙 Scuro");
            applyLightTheme();
        }
        
        showAlert("Tema Aggiornato", "Il tema " + (themeToggle.isSelected() ? "scuro" : "chiaro") + 
                 " è stato applicato!", Alert.AlertType.INFORMATION);
    }
    
    private void handleChangePassword() {
        String currentPassword = currentPasswordField.getText();
        String newPassword = newPasswordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        
        // Validazione
        if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Errore", "Tutti i campi sono obbligatori", Alert.AlertType.ERROR);
            return;
        }
        
        // Verifica password attuale
        if (!passwordEncoder.matches(currentPassword, currentUser.getPassword())) {
            showAlert("Errore", "La password attuale non è corretta", Alert.AlertType.ERROR);
            return;
        }
        
        // Verifica corrispondenza nuove password
        if (!newPassword.equals(confirmPassword)) {
            showAlert("Errore", "Le nuove password non corrispondono", Alert.AlertType.ERROR);
            return;
        }
        
        // Verifica lunghezza minima
        if (newPassword.length() < 6) {
            showAlert("Errore", "La password deve essere lunga almeno 6 caratteri", Alert.AlertType.ERROR);
            return;
        }
        
        // Aggiorna la password
        currentUser.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(currentUser);
        
        // Pulisci i campi
        currentPasswordField.clear();
        newPasswordField.clear();
        confirmPasswordField.clear();
        
        showAlert("Successo", "Password cambiata con successo!", Alert.AlertType.INFORMATION);
    }
    
    private void handleDeleteAccount() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Elimina Account");
        confirm.setHeaderText("⚠️ ATTENZIONE");
        confirm.setContentText("Sei sicuro di voler eliminare il tuo account?\n\n" +
                              "Questa azione è IRREVERSIBILE e comporterà:\n" +
                              "• Eliminazione di tutti i tuoi dati\n" +
                              "• Eliminazione di post, storie e messaggi\n" +
                              "• Perdita permanente dell'account\n\n" +
                              "Vuoi davvero continuare?");
        
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                // In una versione completa, qui elimineremmo l'account
                showAlert("Info", "Funzionalità di eliminazione account non implementata in questa demo.", 
                         Alert.AlertType.INFORMATION);
            }
        });
    }
    
    private void applyDarkTheme() {
        // Applica il tema scuro alla scena corrente
        if (stage != null && stage.getScene() != null) {
            stage.getScene().getStylesheets().clear();
            stage.getScene().getStylesheets().add(
                getClass().getResource("/css/dark-theme.css").toExternalForm()
            );
        }
    }
    
    private void applyLightTheme() {
        // Applica il tema chiaro alla scena corrente
        if (stage != null && stage.getScene() != null) {
            stage.getScene().getStylesheets().clear();
            stage.getScene().getStylesheets().add(
                getClass().getResource("/css/style.css").toExternalForm()
            );
        }
    }
    
    private void createProfileImagesDirectory() {
        try {
            Path dir = Paths.get(PROFILE_IMAGES_DIR);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }
        } catch (IOException e) {
            System.err.println("Errore creazione directory profili: " + e.getMessage());
        }
    }
    
    private String getFileExtension(String fileName) {
        int lastIndexOf = fileName.lastIndexOf(".");
        if (lastIndexOf == -1) {
            return "";
        }
        return fileName.substring(lastIndexOf);
    }
    
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
    
    private void showAlert(String title, String content, Alert.AlertType type) {
        Platform.runLater(() -> {
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(content);
            alert.showAndWait();
        });
    }
}
