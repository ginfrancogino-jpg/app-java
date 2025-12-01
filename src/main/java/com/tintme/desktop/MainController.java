package com.tintme.desktop;

import com.tintme.model.tintmeMessageApp;
import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeWidgetApp;
import com.tintme.service.tintmeChatServiceApp;
import com.tintme.service.tintmeWidgetServiceApp;
import com.tintme.service.tintmeModerationService;
import com.tintme.util.SessionManager;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class MainController {
    
    @FXML
    private TabPane mainTabPane;
    
    @FXML
    private Tab chatTab;
    
    @FXML
    private Tab widgetsTab;
    
    @FXML
    private ListView<HBox> chatListView;
    
    @FXML
    private TextField messageField;
    
    @FXML
    private Button sendButton;
    
    @FXML
    private ListView<String> widgetListView;
    
    @FXML
    private TextArea widgetDetailsArea;
    
    @FXML
    private TextField newWidgetNameField;
    
    @FXML
    private TextArea newWidgetContentArea;
    
    @FXML
    private Button createWidgetButton;
    
    @FXML
    private MenuItem logoutMenuItem;
    
    @FXML
    private MenuItem clearSessionMenuItem;
    
    @FXML
    private MenuItem supportMenuItem;
    
    @FXML
    private Label userLabel;
    
    private tintmeChatServiceApp chatService;
    private tintmeWidgetServiceApp widgetService;
    private tintmeModerationService moderationService;
    
    private tintmeUserApp currentUser;
    private ObservableList<HBox> chatMessages = FXCollections.observableArrayList();
    private ObservableList<String> widgets = FXCollections.observableArrayList();
    private List<tintmeMessageApp> messageHistory = new ArrayList<>();
    private Timeline chatRefreshTimeline;
    
    @FXML
    public void initialize() {
        chatListView.setItems(chatMessages);
        widgetListView.setItems(widgets);
        
        sendButton.setOnAction(event -> sendMessage());
        createWidgetButton.setOnAction(event -> createWidget());
        
        messageField.setOnAction(event -> sendMessage());
        
        widgetListView.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> showWidgetDetails(newValue)
        );
        
        // Gestione menu items
        if (logoutMenuItem != null) {
            logoutMenuItem.setOnAction(event -> handleLogout());
        }
        
        if (clearSessionMenuItem != null) {
            clearSessionMenuItem.setOnAction(event -> handleClearSession());
        }
        
        if (supportMenuItem != null) {
            supportMenuItem.setOnAction(event -> openSupportCenter());
        }
        
        // Configura auto-refresh della chat ogni 2 secondi
        startChatAutoRefresh();
    }
    
    public void setCurrentUser(tintmeUserApp user) {
        this.currentUser = user;
        
        // Mostra username nell'header
        if (userLabel != null) {
            userLabel.setText("👤 " + user.getUsername());
        }
        
        if (chatService != null) {
            chatService.addUser(user.getUsername());
            // Carica lo storico dei messaggi
            loadChatHistory();
        }
        if (widgetService != null) {
            loadWidgets();
        }
    }
    
    public void setServices(tintmeChatServiceApp chatService, tintmeWidgetServiceApp widgetService) {
        this.chatService = chatService;
        this.widgetService = widgetService;
    }
    
    public void setModerationService(tintmeModerationService moderationService) {
        this.moderationService = moderationService;
    }
    
    /**
     * Avvia l'auto-refresh della chat ogni 2 secondi
     */
    private void startChatAutoRefresh() {
        if (chatRefreshTimeline != null) {
            chatRefreshTimeline.stop();
        }
        
        chatRefreshTimeline = new Timeline(new KeyFrame(Duration.seconds(2), event -> {
            if (chatService != null) {
                loadChatHistory();
            }
        }));
        
        chatRefreshTimeline.setCycleCount(Animation.INDEFINITE);
        chatRefreshTimeline.play();
    }
    
    /**
     * Ferma l'auto-refresh della chat
     */
    private void stopChatAutoRefresh() {
        if (chatRefreshTimeline != null) {
            chatRefreshTimeline.stop();
        }
    }
    
    /**
     * Carica lo storico dei messaggi dal database
     */
    private void loadChatHistory() {
        if (chatService == null) {
            return;
        }
        
        Platform.runLater(() -> {
            chatMessages.clear();
            List<tintmeMessageApp> history = chatService.getAllMessages();
            
            for (tintmeMessageApp message : history) {
                chatMessages.add(createMessageBox(message));
            }
            
            // Scorri fino all'ultimo messaggio
            if (!chatMessages.isEmpty()) {
                chatListView.scrollTo(chatMessages.size() - 1);
            }
        });
    }
    
    private HBox createMessageBox(tintmeMessageApp message) {
        HBox messageBox = new HBox(10);
        messageBox.setAlignment(Pos.CENTER_LEFT);
        
        Label senderLabel = new Label(message.getSender() + ":");
        senderLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2196F3;");
        
        Label contentLabel = new Label(message.getContent());
        contentLabel.setWrapText(true);
        
        Label timeLabel = new Label(formatTime(message.getTimestamp()));
        timeLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: gray;");
        
        messageBox.getChildren().addAll(senderLabel, contentLabel, timeLabel);
        
        return messageBox;
    }
    
    private String formatTime(LocalDateTime time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return time.format(formatter);
    }
    
    private void sendMessage() {
        String content = messageField.getText().trim();
        
        if (content.isEmpty()) {
            return;
        }
        
        // Invia il messaggio attraverso il servizio (che include la moderazione)
        tintmeModerationService.ModerationResult result = 
            chatService.sendMessage(currentUser.getUsername(), content);
        
        if (!result.isAllowed()) {
            // Mostra alert all'utente
            showModerationAlert(result);
        } else {
            // Messaggio inviato con successo - ricarica la chat per mostrarlo
            loadChatHistory();
        }
        
        messageField.clear();
        
        Platform.runLater(() -> {
            if (!chatMessages.isEmpty()) {
                chatListView.scrollTo(chatMessages.size() - 1);
            }
        });
    }
    
    private void showModerationAlert(tintmeModerationService.ModerationResult result) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Messaggio Bloccato");
            alert.setHeaderText("Il tuo messaggio è stato bloccato dal bot moderatore");
            alert.setContentText(result.getReason() + "\n\n" +
                "Gravità: " + result.getSeverity() + "\n\n" +
                "⚠️ Avvertimento registrato. Comportamenti ripetuti possono portare a timeout o ban.");
            alert.showAndWait();
        });
    }
    
    private void loadWidgets() {
        List<tintmeWidgetApp> widgetList = widgetService.getAllWidgets();
        widgets.clear();
        
        for (tintmeWidgetApp widget : widgetList) {
            widgets.add(widget.getName());
        }
    }
    
    private void showWidgetDetails(String selectedWidget) {
        if (selectedWidget == null) {
            return;
        }
        
        List<tintmeWidgetApp> allWidgets = widgetService.getAllWidgets();
        
        for (tintmeWidgetApp widget : allWidgets) {
            if (widget.getName().equals(selectedWidget)) {
                widgetDetailsArea.setText(
                    "Nome: " + widget.getName() + "\n\n" +
                    "Descrizione:\n" + widget.getDescription()
                );
                break;
            }
        }
    }
    
    /**
     * Gestisce il logout dell'utente
     */
    private void handleLogout() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Logout");
        confirm.setHeaderText("Conferma Logout");
        confirm.setContentText("Vuoi effettuare il logout?\nLa sessione salvata verrà mantenuta.");
        
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    // Ferma auto-refresh
                    stopChatAutoRefresh();
                    
                    // Rimuovi utente dalla chat
                    if (chatService != null && currentUser != null) {
                        chatService.removeUser(currentUser.getUsername());
                    }
                    
                    System.out.println("✅ Logout effettuato");
                    
                    // Chiudi l'applicazione - verrà riavviata mostrando il login
                    Platform.exit();
                } catch (Exception e) {
                    e.printStackTrace();
                    showAlert("Errore", "Impossibile effettuare il logout: " + e.getMessage());
                }
            }
        });
    }
    
    /**
     * Cancella la sessione salvata
     */
    private void handleClearSession() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Cancella Sessione");
        confirm.setHeaderText("Conferma Cancellazione");
        confirm.setContentText("Vuoi cancellare la sessione salvata?\nAl prossimo avvio dovrai effettuare nuovamente il login.");
        
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                SessionManager.clearSession();
                
                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.setTitle("Sessione Cancellata");
                info.setHeaderText(null);
                info.setContentText("La sessione salvata è stata cancellata.\nAl prossimo avvio dovrai effettuare nuovamente il login.");
                info.showAndWait();
                
                System.out.println("🗑️ Sessione salvata cancellata");
            }
        });
    }
    
    /**
     * Apre il Centro Assistenza nel browser predefinito
     */
    private void openSupportCenter() {
        try {
            String url = "http://localhost:8080/support.html";
            java.awt.Desktop desktop = java.awt.Desktop.getDesktop();
            
            if (desktop.isSupported(java.awt.Desktop.Action.BROWSE)) {
                desktop.browse(new java.net.URI(url));
                System.out.println("🆘 Apertura Centro Assistenza: " + url);
            } else {
                // Fallback per sistemi che non supportano Desktop.browse()
                String os = System.getProperty("os.name").toLowerCase();
                Runtime runtime = Runtime.getRuntime();
                
                if (os.contains("mac")) {
                    runtime.exec("open " + url);
                } else if (os.contains("win")) {
                    runtime.exec("rundll32 url.dll,FileProtocolHandler " + url);
                } else if (os.contains("nix") || os.contains("nux")) {
                    runtime.exec("xdg-open " + url);
                }
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore");
            alert.setHeaderText("Impossibile aprire il Centro Assistenza");
            alert.setContentText("URL: http://localhost:8080/support.html\n\n" +
                "Assicurati che l'applicazione sia in esecuzione e riprova.\n\n" +
                "Errore: " + e.getMessage());
            alert.showAndWait();
            e.printStackTrace();
        }
    }
    
    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    
    private void createWidget() {
        String name = newWidgetNameField.getText().trim();
        String description = newWidgetContentArea.getText().trim();
        
        if (name.isEmpty() || description.isEmpty()) {
            showAlert("Errore", "Nome e descrizione sono obbligatori", Alert.AlertType.ERROR);
            return;
        }
        
        tintmeWidgetApp widget = new tintmeWidgetApp(name, description);
        widgetService.createWidget(widget);
        
        newWidgetNameField.clear();
        newWidgetContentArea.clear();
        loadWidgets();
        
        showAlert("Successo", "Widget creato con successo!", Alert.AlertType.INFORMATION);
    }
    
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
