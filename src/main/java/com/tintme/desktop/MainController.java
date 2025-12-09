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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Priority;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class MainController {
    
    // === FUTURISTIC UI COMPONENTS ===
    // Navbar
    @FXML
    private TextField searchField;
    @FXML
    private Button quickPostButton;
    @FXML
    private Button quickChatButton;
    @FXML
    private Button quickWidgetButton;
    @FXML
    private MenuButton userMenuButton;
    @FXML
    private Label userLabelNav;
    @FXML
    private javafx.scene.shape.Circle userPresence;
    
    // Sidebar navigation buttons
    @FXML
    private VBox sidebar;
    @FXML
    private Button navHome;
    @FXML
    private Button navChat;
    @FXML
    private Button navPrivateChat;
    @FXML
    private Button navLeaderboard;
    @FXML
    private Button navWidgets;
    @FXML
    private Button navDashboard;
    @FXML
    private Button navVulnerability;
    @FXML
    private Button navCreative;
    @FXML
    private Button navKindness;
    @FXML
    private Button navChallenges;
    @FXML
    private Button navColorProfile;
    @FXML
    private Button navQuiz;
    @FXML
    private Button navSocial;
    @FXML
    private Button navCalls;
    @FXML
    private Button navAdmin;
    
    // Content area stack
    @FXML
    private StackPane contentStack;
    @FXML
    private ScrollPane homeView;
    @FXML
    private VBox chatView;
    @FXML
    private VBox privateChatView;
    @FXML
    private VBox leaderboardView;
    @FXML
    private VBox widgetGalleryView;
    @FXML
    private VBox dashboardView;
    @FXML
    private VBox vulnerabilityView;
    @FXML
    private VBox creativeView;
    @FXML
    private VBox kindnessView;
    @FXML
    private VBox challengesView;
    @FXML
    private VBox colorProfileView;
    @FXML
    private VBox quizView;
    @FXML
    private VBox socialView;
    @FXML
    private VBox callsView;
    @FXML
    private VBox adminView;
    @FXML
    private VBox settingsView;
    
    // Right panel components
    @FXML
    private VBox rightPanel;
    @FXML
    private Label userLabel;
    @FXML
    private Label userInitials;
    @FXML
    private javafx.scene.shape.Circle levelBorder;
    @FXML
    private Label levelBadge;
    @FXML
    private Label xpLabel;
    @FXML
    private ProgressBar xpProgressBar;
    @FXML
    private VBox onlineUsersList;
    @FXML
    private VBox trendingWidgetsList;
    
    // Old UI Components (kept for compatibility)
    @FXML
    private Button floatingHomeButton;
    
    // Content containers
    @FXML
    private VBox dashboardContent;
    
    @FXML
    private VBox chatContent;
    
    @FXML
    private VBox privateChatContent;
    
    @FXML
    private VBox vulnerabilityContent;
    
    @FXML
    private VBox creativeContent;
    
    @FXML
    private VBox kindnessContent;
    
    @FXML
    private VBox challengesContent;
    
    @FXML
    private VBox quizContent;
    
    @FXML
    private VBox socialContent;
    
    @FXML
    private VBox widgetsContent;
    
    @FXML
    private VBox leaderboardContent;
    
    @FXML
    private VBox callsContent;
    
    @FXML
    private VBox settingsContent;
    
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
    
    // Services and data
    private tintmeChatServiceApp chatService;
    private tintmeWidgetServiceApp widgetService;
    private tintmeModerationService moderationService;
    private com.tintme.service.tintmePrivateChatService privateChatService;
    
    private tintmeUserApp currentUser;
    private ObservableList<HBox> chatMessages = FXCollections.observableArrayList();
    private ObservableList<String> widgets = FXCollections.observableArrayList();
    private List<tintmeMessageApp> messageHistory = new ArrayList<>();
    private Timeline chatRefreshTimeline;
    
    @FXML
    public void initialize() {
        // Only initialize old UI components if they exist (for backward compatibility)
        if (chatListView != null) {
            chatListView.setItems(chatMessages);
        }
        
        if (widgetListView != null) {
            widgetListView.setItems(widgets);
        }
        
        if (sendButton != null) {
            sendButton.setOnAction(event -> sendMessage());
        }
        
        if (createWidgetButton != null) {
            createWidgetButton.setOnAction(event -> createWidget());
        }
        
        if (messageField != null) {
            messageField.setOnAction(event -> sendMessage());
        }
        
        if (widgetListView != null) {
            widgetListView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> showWidgetDetails(newValue)
            );
        }
        
        // Gestione menu items
        if (logoutMenuItem != null) {
            logoutMenuItem.setOnAction(event -> handleLogout());
        }
        
        if (clearSessionMenuItem != null) {
            clearSessionMenuItem.setOnAction(event -> handleClearSession());
        }
        
        if (supportMenuItem != null) {
            supportMenuItem.setOnAction(event -> openSupportInApp());
        }
        
        // Initialize futuristic UI components
        initializeFuturisticUI();
        
        // Configura auto-refresh della chat ogni 2 secondi
        startChatAutoRefresh();
    }
    
    /**
     * Inizializza le WebView per mostrare le funzionalità web nell'app
     */
    private void initializeWebViews() {
        String baseUrl = "http://localhost:8080";
        
        // Dashboard
        if (dashboardContent != null) {
            loadWebViewContent(dashboardContent, baseUrl + "/dashboard");
        }
        
        // Vulnerability/Spazio Autentico
        if (vulnerabilityContent != null) {
            loadWebViewContent(vulnerabilityContent, baseUrl + "/vulnerability");
        }
        
        // Creative Studio
        if (creativeContent != null) {
            loadWebViewContent(creativeContent, baseUrl + "/creative-studio");
        }
        
        // Kindness Wall
        if (kindnessContent != null) {
            loadWebViewContent(kindnessContent, baseUrl + "/kindness");
        }
        
        // Challenges
        if (challengesContent != null) {
            loadWebViewContent(challengesContent, baseUrl + "/challenges");
        }
        
        // Leaderboard
        if (leaderboardContent != null) {
            loadWebViewContent(leaderboardContent, baseUrl + "/leaderboard");
        }
    }
    
    /**
     * Carica contenuto in una WebView
     */
    private void loadWebViewContent(VBox container, String url) {
        if (container == null) {
            return;
        }
        
        // Trova la WebView nel container
        container.getChildren().stream()
            .filter(node -> node instanceof javafx.scene.web.WebView)
            .findFirst()
            .ifPresent(node -> {
                javafx.scene.web.WebView webView = (javafx.scene.web.WebView) node;
                webView.getEngine().setJavaScriptEnabled(true);
                webView.getEngine().load(url);
                System.out.println("📱 Caricamento pagina nell'app: " + url);
            });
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
    
    public void setPrivateChatService(com.tintme.service.tintmePrivateChatService privateChatService) {
        this.privateChatService = privateChatService;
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
    @FXML
    public void handleLogout() {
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
     * Apre il Centro Assistenza nell'app desktop
     */
    private void openSupportInApp() {
        try {
            // Crea una nuova finestra con WebView per il supporto
            javafx.stage.Stage supportStage = new javafx.stage.Stage();
            
            VBox root = new VBox();
            javafx.scene.web.WebView webView = new javafx.scene.web.WebView();
            webView.setPrefSize(900, 700);
            webView.getEngine().setJavaScriptEnabled(true);
            webView.getEngine().load("http://localhost:8080/support.html");
            
            root.getChildren().add(webView);
            
            Scene scene = new Scene(root, 900, 700);
            supportStage.setTitle("🆘 Centro Assistenza - TINTME");
            supportStage.setScene(scene);
            supportStage.show();
            
            System.out.println("🆘 Centro Assistenza aperto nell'app");
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore");
            alert.setHeaderText("Impossibile aprire il Centro Assistenza");
            alert.setContentText("Assicurati che l'applicazione sia in esecuzione.\n\n" +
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
    
    // Initialize futuristic UI components
    private void initializeFuturisticUI() {
        // Update user display if components exist
        if (userLabel != null && currentUser != null) {
            userLabel.setText(currentUser.getUsername());
        }
        
        if (userLabelNav != null && currentUser != null) {
            userLabelNav.setText(currentUser.getUsername());
        }
        
        if (userInitials != null && currentUser != null) {
            String initials = currentUser.getUsername().substring(0, Math.min(2, currentUser.getUsername().length())).toUpperCase();
            userInitials.setText(initials);
        }
        
        // Set default XP values (will be updated later from database)
        if (xpProgressBar != null) {
            xpProgressBar.setProgress(0.0);
        }
        
        if (levelBadge != null) {
            levelBadge.setText("LV 1");
        }
        
        if (xpLabel != null) {
            xpLabel.setText("0 / 100 XP");
        }
        
        // Show admin button if user is admin
        if (navAdmin != null && currentUser != null) {
            // TODO: Check if user has admin role
            navAdmin.setVisible(false);
            navAdmin.setManaged(false);
        }
    }
    
    // === FUTURISTIC UI NAVIGATION METHODS ===
    
    private void setActiveNav(Button activeButton) {
        // Remove active class from all navigation buttons
        navHome.getStyleClass().remove("active");
        navChat.getStyleClass().remove("active");
        navPrivateChat.getStyleClass().remove("active");
        navLeaderboard.getStyleClass().remove("active");
        navWidgets.getStyleClass().remove("active");
        navDashboard.getStyleClass().remove("active");
        navVulnerability.getStyleClass().remove("active");
        navCreative.getStyleClass().remove("active");
        navKindness.getStyleClass().remove("active");
        navChallenges.getStyleClass().remove("active");
        navColorProfile.getStyleClass().remove("active");
        navQuiz.getStyleClass().remove("active");
        navSocial.getStyleClass().remove("active");
        navCalls.getStyleClass().remove("active");
        if (navAdmin != null) navAdmin.getStyleClass().remove("active");
        
        // Add active class to clicked button
        if (!activeButton.getStyleClass().contains("active")) {
            activeButton.getStyleClass().add("active");
        }
    }
    
    private void hideAllViews() {
        homeView.setVisible(false);
        homeView.setManaged(false);
        if (chatView != null) { chatView.setVisible(false); chatView.setManaged(false); }
        if (privateChatView != null) { privateChatView.setVisible(false); privateChatView.setManaged(false); }
        if (leaderboardView != null) { leaderboardView.setVisible(false); leaderboardView.setManaged(false); }
        if (widgetGalleryView != null) { widgetGalleryView.setVisible(false); widgetGalleryView.setManaged(false); }
        if (dashboardView != null) { dashboardView.setVisible(false); dashboardView.setManaged(false); }
        if (vulnerabilityView != null) { vulnerabilityView.setVisible(false); vulnerabilityView.setManaged(false); }
        if (creativeView != null) { creativeView.setVisible(false); creativeView.setManaged(false); }
        if (kindnessView != null) { kindnessView.setVisible(false); kindnessView.setManaged(false); }
        if (challengesView != null) { challengesView.setVisible(false); challengesView.setManaged(false); }
        if (colorProfileView != null) { colorProfileView.setVisible(false); colorProfileView.setManaged(false); }
        if (quizView != null) { quizView.setVisible(false); quizView.setManaged(false); }
        if (socialView != null) { socialView.setVisible(false); socialView.setManaged(false); }
        if (callsView != null) { callsView.setVisible(false); callsView.setManaged(false); }
        if (adminView != null) { adminView.setVisible(false); adminView.setManaged(false); }
        if (settingsView != null) { settingsView.setVisible(false); settingsView.setManaged(false); }
    }
    
    @FXML
    public void showHome() {
        setActiveNav(navHome);
        hideAllViews();
        homeView.setVisible(true);
        homeView.setManaged(true);
        loadHomeFeed();
    }
    
    @FXML
    public void showChat() {
        setActiveNav(navChat);
        hideAllViews();
        if (chatView == null || chatView.getChildren().isEmpty()) {
            loadChatView();
        }
        if (chatView != null) {
            chatView.setVisible(true);
            chatView.setManaged(true);
        }
    }
    
    @FXML
    public void showPrivateChat() {
        setActiveNav(navPrivateChat);
        hideAllViews();
        if (privateChatView == null || privateChatView.getChildren().isEmpty()) {
            loadPrivateChatView();
        }
        if (privateChatView != null) {
            privateChatView.setVisible(true);
            privateChatView.setManaged(true);
        }
    }
    
    @FXML
    public void showLeaderboard() {
        setActiveNav(navLeaderboard);
        hideAllViews();
        if (leaderboardView == null || leaderboardView.getChildren().isEmpty()) {
            loadLeaderboardView();
        }
        if (leaderboardView != null) {
            leaderboardView.setVisible(true);
            leaderboardView.setManaged(true);
        }
    }
    
    @FXML
    public void showWidgetGallery() {
        setActiveNav(navWidgets);
        hideAllViews();
        if (widgetGalleryView == null || widgetGalleryView.getChildren().isEmpty()) {
            loadWidgetGalleryView();
        }
        if (widgetGalleryView != null) {
            widgetGalleryView.setVisible(true);
            widgetGalleryView.setManaged(true);
        }
    }
    
    @FXML
    public void showDashboard() {
        setActiveNav(navDashboard);
        hideAllViews();
        if (dashboardView == null || dashboardView.getChildren().isEmpty()) {
            loadWebView(dashboardView, "http://localhost:8080/dashboard", "📊 DASHBOARD");
        }
        if (dashboardView != null) {
            dashboardView.setVisible(true);
            dashboardView.setManaged(true);
        }
    }
    
    @FXML
    public void showVulnerability() {
        setActiveNav(navVulnerability);
        hideAllViews();
        if (vulnerabilityView == null || vulnerabilityView.getChildren().isEmpty()) {
            loadWebView(vulnerabilityView, "http://localhost:8080/vulnerability", "🛡️ SPAZIO AUTENTICO");
        }
        if (vulnerabilityView != null) {
            vulnerabilityView.setVisible(true);
            vulnerabilityView.setManaged(true);
        }
    }
    
    @FXML
    public void showCreative() {
        setActiveNav(navCreative);
        hideAllViews();
        if (creativeView == null || creativeView.getChildren().isEmpty()) {
            loadWebView(creativeView, "http://localhost:8080/creative-studio", "🎭 CREATIVE STUDIO");
        }
        if (creativeView != null) {
            creativeView.setVisible(true);
            creativeView.setManaged(true);
        }
    }
    
    @FXML
    public void showKindness() {
        setActiveNav(navKindness);
        hideAllViews();
        if (kindnessView == null || kindnessView.getChildren().isEmpty()) {
            loadWebView(kindnessView, "http://localhost:8080/kindness", "💖 MURO GENTILEZZA");
        }
        if (kindnessView != null) {
            kindnessView.setVisible(true);
            kindnessView.setManaged(true);
        }
    }
    
    @FXML
    public void showChallenges() {
        setActiveNav(navChallenges);
        hideAllViews();
        if (challengesView == null || challengesView.getChildren().isEmpty()) {
            loadWebView(challengesView, "http://localhost:8080/challenges", "🎯 SFIDE");
        }
        if (challengesView != null) {
            challengesView.setVisible(true);
            challengesView.setManaged(true);
        }
    }
    
    @FXML
    public void showColorProfile() {
        setActiveNav(navColorProfile);
        hideAllViews();
        if (colorProfileView == null || colorProfileView.getChildren().isEmpty()) {
            loadWebView(colorProfileView, "http://localhost:8080/color-profile", "🎨 PROFILO COLORE");
        }
        if (colorProfileView != null) {
            colorProfileView.setVisible(true);
            colorProfileView.setManaged(true);
        }
    }
    
    @FXML
    public void showQuiz() {
        setActiveNav(navQuiz);
        hideAllViews();
        if (quizView == null || quizView.getChildren().isEmpty()) {
            loadQuizView();
        }
        if (quizView != null) {
            quizView.setVisible(true);
            quizView.setManaged(true);
        }
    }
    
    @FXML
    public void showSocial() {
        setActiveNav(navSocial);
        hideAllViews();
        if (socialView == null || socialView.getChildren().isEmpty()) {
            loadSocialView();
        }
        if (socialView != null) {
            socialView.setVisible(true);
            socialView.setManaged(true);
        }
    }
    
    @FXML
    public void showCalls() {
        setActiveNav(navCalls);
        hideAllViews();
        if (callsView == null || callsView.getChildren().isEmpty()) {
            loadCallsView();
        }
        if (callsView != null) {
            callsView.setVisible(true);
            callsView.setManaged(true);
        }
    }
    
    @FXML
    public void showAdmin() {
        setActiveNav(navAdmin);
        hideAllViews();
        if (adminView == null || adminView.getChildren().isEmpty()) {
            loadAdminView();
        }
        if (adminView != null) {
            adminView.setVisible(true);
            adminView.setManaged(true);
        }
    }
    
    @FXML
    public void showSettings() {
        hideAllViews();
        if (settingsView == null || settingsView.getChildren().isEmpty()) {
            loadSettingsView();
        }
        if (settingsView != null) {
            settingsView.setVisible(true);
            settingsView.setManaged(true);
        }
    }
    
    @FXML
    public void showProfile() {
        // TODO: Implement profile view
        System.out.println("Profile view not yet implemented");
    }
    
    // Quick Actions
    @FXML
    public void createQuickPost() {
        showSocial();
        // TODO: Auto-focus on post creation
    }
    
    @FXML
    public void createQuickChat() {
        showChat();
        // TODO: Auto-focus on message input
    }
    
    @FXML
    public void createQuickWidget() {
        showWidgetGallery();
        // TODO: Open widget creation dialog
    }
    
    // Helper methods to load views
    private void loadHomeFeed() {
        // TODO: Load home feed with posts and activities
        System.out.println("Loading home feed...");
    }
    
    private void loadChatView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/public-chat-futuristic.fxml"));
            chatView = loader.load();
            contentStack.getChildren().add(chatView);
        } catch (Exception e) {
            System.err.println("Error loading chat view: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void loadPrivateChatView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/private-chat.fxml"));
            // Set controller factory to use Spring context
            loader.setControllerFactory(param -> {
                try {
                    // Get the bean from Spring context if available
                    if (param.equals(com.tintme.desktop.PrivateChatController.class)) {
                        // Create a new instance since Spring context might not be directly accessible
                        com.tintme.desktop.PrivateChatController controller = new com.tintme.desktop.PrivateChatController();
                        // Initialize the controller with necessary services
                        if (currentUser != null) {
                            controller.setCurrentUser(currentUser);
                        }
                        return controller;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return null;
            });
            privateChatView = loader.load();
            contentStack.getChildren().add(privateChatView);
            
            // Get the controller and initialize it
            Object controller = loader.getController();
            if (controller instanceof com.tintme.desktop.PrivateChatController) {
                com.tintme.desktop.PrivateChatController privateChatController = 
                    (com.tintme.desktop.PrivateChatController) controller;
                if (currentUser != null) {
                    privateChatController.setCurrentUser(currentUser);
                }
                if (privateChatService != null) {
                    privateChatController.setService(privateChatService);
                }
                if (moderationService != null) {
                    privateChatController.setModerationService(moderationService);
                }
                System.out.println("✅ PrivateChatController inizializzato nella vista futuristica");
            }
        } catch (Exception e) {
            System.err.println("Error loading private chat view: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void loadLeaderboardView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/leaderboard-futuristic.fxml"));
            leaderboardView = loader.load();
            contentStack.getChildren().add(leaderboardView);
        } catch (Exception e) {
            System.err.println("Error loading leaderboard view: " + e.getMessage());
        }
    }
    
    private void loadWidgetGalleryView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/widget-gallery-futuristic.fxml"));
            widgetGalleryView = loader.load();
            contentStack.getChildren().add(widgetGalleryView);
        } catch (Exception e) {
            System.err.println("Error loading widget gallery view: " + e.getMessage());
        }
    }
    
    private void loadWebView(VBox container, String url, String title) {
        try {
            javafx.scene.web.WebView webView = new javafx.scene.web.WebView();
            webView.getEngine().load(url);
            webView.setPrefHeight(800);
            
            VBox wrapper = new VBox(15);
            wrapper.getStyleClass().add("content-area");
            wrapper.setPadding(new javafx.geometry.Insets(20));
            
            HBox header = new HBox(15);
            header.setAlignment(Pos.CENTER_LEFT);
            Label titleLabel = new Label(title);
            titleLabel.getStyleClass().add("title-large");
            header.getChildren().add(titleLabel);
            
            StackPane webViewContainer = new StackPane(webView);
            webViewContainer.getStyleClass().add("futuristic-card");
            VBox.setVgrow(webViewContainer, javafx.scene.layout.Priority.ALWAYS);
            
            wrapper.getChildren().addAll(header, webViewContainer);
            
            container.getChildren().clear();
            container.getChildren().add(wrapper);
        } catch (Exception e) {
            System.err.println("Error loading WebView for " + title + ": " + e.getMessage());
        }
    }
    
    private void loadQuizView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/quiz.fxml"));
            quizView = loader.load();
            contentStack.getChildren().add(quizView);
        } catch (Exception e) {
            System.err.println("Error loading quiz view: " + e.getMessage());
        }
    }
    
    private void loadSocialView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/social.fxml"));
            socialView = loader.load();
            contentStack.getChildren().add(socialView);
        } catch (Exception e) {
            System.err.println("Error loading social view: " + e.getMessage());
        }
    }
    
    private void loadCallsView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/calls.fxml"));
            callsView = loader.load();
            contentStack.getChildren().add(callsView);
        } catch (Exception e) {
            System.err.println("Error loading calls view: " + e.getMessage());
        }
    }
    
    private void loadSettingsView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/settings.fxml"));
            settingsView = loader.load();
            contentStack.getChildren().add(settingsView);
        } catch (Exception e) {
            System.err.println("Error loading settings view: " + e.getMessage());
        }
    }
    
    private void loadAdminView() {
        // TODO: Implement admin panel view
        Label placeholder = new Label("Admin Panel - Coming Soon");
        placeholder.setStyle("-fx-text-fill: white; -fx-font-size: 24px;");
        adminView = new VBox(placeholder);
        adminView.setAlignment(Pos.CENTER);
        contentStack.getChildren().add(adminView);
    }
    
    // Update XP display
    public void updateXPDisplay(int currentXP, int levelXP, int level) {
        if (xpLabel != null) {
            xpLabel.setText(currentXP + " / " + levelXP + " XP");
        }
        if (xpProgressBar != null) {
            double progress = (double) currentXP / levelXP;
            xpProgressBar.setProgress(progress);
        }
        if (levelBadge != null) {
            levelBadge.setText("LV " + level);
        }
        
        // Update level border color based on level
        if (levelBorder != null) {
            updateLevelBorderColor(level);
        }
    }
    
    private void updateLevelBorderColor(int level) {
        levelBorder.getStyleClass().removeAll("avatar-gray", "avatar-bronze", "avatar-silver", 
                                             "avatar-gold", "avatar-platinum", "avatar-diamond");
        
        if (level < 5) {
            levelBorder.getStyleClass().add("avatar-gray");
        } else if (level < 10) {
            levelBorder.getStyleClass().add("avatar-bronze");
        } else if (level < 20) {
            levelBorder.getStyleClass().add("avatar-silver");
        } else if (level < 30) {
            levelBorder.getStyleClass().add("avatar-gold");
        } else if (level < 50) {
            levelBorder.getStyleClass().add("avatar-platinum");
        } else {
            levelBorder.getStyleClass().add("avatar-diamond");
        }
    }
}
