package com.tintme.desktop;

import com.tintme.model.tintmePrivateChatApp;
import com.tintme.model.tintmePrivateMessage;
import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeChatReport;
import com.tintme.service.tintmePrivateChatService;
import com.tintme.service.tintmeModerationService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PrivateChatController {
    
    @FXML
    private ListView<HBox> chatListView;
    
    @FXML
    private ListView<String> contactsListView;
    
    @FXML
    private TextField messageField;
    
    @FXML
    private Button sendButton;
    
    @FXML
    private Button generateLinkButton;
    
    @FXML
    private TextField chatLinkField;
    
    @FXML
    private Button copyLinkButton;
    
    @FXML
    private TextField joinChatField;
    
    @FXML
    private Button joinChatButton;
    
    @FXML
    private Label chatWithLabel;
    
    @FXML
    private MenuButton reportMenuButton;
    
    @FXML
    private MenuItem reportHarassmentItem;
    
    @FXML
    private MenuItem reportHateSpeechItem;
    
    @FXML
    private MenuItem reportSpamItem;
    
    @FXML
    private MenuItem reportInappropriateItem;
    
    @FXML
    private MenuItem reportThreatsItem;
    
    @FXML
    private MenuItem reportOtherItem;
    
    private tintmePrivateChatService privateChatService;
    private tintmeModerationService moderationService;
    private tintmeUserApp currentUser;
    private ObservableList<HBox> chatMessages = FXCollections.observableArrayList();
    private ObservableList<String> contacts = FXCollections.observableArrayList();
    private List<tintmePrivateChatApp> userChats;
    private tintmePrivateChatApp currentChat;
    
    @FXML
    public void initialize() {
        chatListView.setItems(chatMessages);
        contactsListView.setItems(contacts);
        
        sendButton.setOnAction(event -> sendMessage());
        messageField.setOnAction(event -> sendMessage());
        
        generateLinkButton.setOnAction(event -> generateChatLink());
        copyLinkButton.setOnAction(event -> copyChatLink());
        joinChatButton.setOnAction(event -> joinChat());
        
        // Gestione menu segnalazioni
        reportHarassmentItem.setOnAction(event -> reportChat(tintmeChatReport.ReportType.HARASSMENT));
        reportHateSpeechItem.setOnAction(event -> reportChat(tintmeChatReport.ReportType.HATE_SPEECH));
        reportSpamItem.setOnAction(event -> reportChat(tintmeChatReport.ReportType.SPAM));
        reportInappropriateItem.setOnAction(event -> reportChat(tintmeChatReport.ReportType.INAPPROPRIATE));
        reportThreatsItem.setOnAction(event -> reportChat(tintmeChatReport.ReportType.THREATS));
        reportOtherItem.setOnAction(event -> reportChat(tintmeChatReport.ReportType.OTHER));
        
        // Nascondi il menu report inizialmente
        reportMenuButton.setVisible(false);
        
        contactsListView.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> openChat(newValue)
        );
    }
    
    public void setCurrentUser(tintmeUserApp user) {
        this.currentUser = user;
        loadContacts();
    }
    
    public void setService(tintmePrivateChatService service) {
        this.privateChatService = service;
    }
    
    public void setModerationService(tintmeModerationService service) {
        this.moderationService = service;
    }
    
    private void loadContacts() {
        if (privateChatService == null || currentUser == null) {
            return;
        }
        
        contacts.clear();
        userChats = privateChatService.getUserChats(currentUser.getUsername());
        
        for (tintmePrivateChatApp chat : userChats) {
            String otherUser = privateChatService.getOtherUser(chat, currentUser.getUsername());
            String displayText = otherUser;
            if (chat.getLastMessage() != null) {
                displayText += " - " + chat.getLastMessage().substring(0, Math.min(30, chat.getLastMessage().length()));
            }
            contacts.add(displayText);
        }
    }
    
    private void openChat(String contactDisplay) {
        if (contactDisplay == null || userChats == null) {
            return;
        }
        
        // Trova la chat corrispondente
        String contactName = contactDisplay.split(" - ")[0];
        for (tintmePrivateChatApp chat : userChats) {
            String otherUser = privateChatService.getOtherUser(chat, currentUser.getUsername());
            if (otherUser.equals(contactName)) {
                currentChat = chat;
                chatWithLabel.setText("Chat con: " + otherUser);
                // Mostra il menu per segnalare
                reportMenuButton.setVisible(true);
                loadChatMessages();
                break;
            }
        }
    }
    
    private void loadChatMessages() {
        if (currentChat == null) {
            return;
        }
        
        chatMessages.clear();
        List<tintmePrivateMessage> messages = privateChatService.getChatMessages(currentChat.getChatId());
        
        for (tintmePrivateMessage msg : messages) {
            chatMessages.add(createMessageBox(msg));
        }
        
        Platform.runLater(() -> {
            if (!chatMessages.isEmpty()) {
                chatListView.scrollTo(chatMessages.size() - 1);
            }
        });
    }
    
    private HBox createMessageBox(tintmePrivateMessage message) {
        HBox messageBox = new HBox(10);
        boolean isSentByMe = message.getSender().equals(currentUser.getUsername());
        
        if (isSentByMe) {
            messageBox.setAlignment(Pos.CENTER_RIGHT);
        } else {
            messageBox.setAlignment(Pos.CENTER_LEFT);
        }
        
        VBox contentBox = new VBox(5);
        
        Label senderLabel = new Label(message.getSender());
        senderLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 11px; " + 
                           (isSentByMe ? "-fx-text-fill: #1976D2;" : "-fx-text-fill: #4CAF50;"));
        
        Label contentLabel = new Label(message.getContent());
        contentLabel.setWrapText(true);
        contentLabel.setMaxWidth(400);
        contentLabel.setStyle("-fx-background-color: " + (isSentByMe ? "#E3F2FD;" : "#F1F8E9;") + 
                            "; -fx-padding: 8px; -fx-background-radius: 10px;");
        
        Label timeLabel = new Label(formatTime(message.getTimestamp()));
        timeLabel.setStyle("-fx-font-size: 9px; -fx-text-fill: gray;");
        
        contentBox.getChildren().addAll(senderLabel, contentLabel, timeLabel);
        messageBox.getChildren().add(contentBox);
        
        return messageBox;
    }
    
    private String formatTime(LocalDateTime time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return time.format(formatter);
    }
    
    private void sendMessage() {
        if (currentChat == null) {
            showAlert("Errore", "Seleziona prima una chat", Alert.AlertType.WARNING);
            return;
        }
        
        String content = messageField.getText().trim();
        if (content.isEmpty()) {
            return;
        }
        
        String receiver = privateChatService.getOtherUser(currentChat, currentUser.getUsername());
        tintmePrivateMessage message = privateChatService.sendMessage(
            currentChat.getChatId(),
            currentUser.getUsername(),
            receiver,
            content
        );
        
        chatMessages.add(createMessageBox(message));
        messageField.clear();
        
        Platform.runLater(() -> {
            if (!chatMessages.isEmpty()) {
                chatListView.scrollTo(chatMessages.size() - 1);
            }
        });
        
        loadContacts(); // Aggiorna la lista per mostrare l'ultimo messaggio
    }
    
    private void generateChatLink() {
        if (privateChatService == null) {
            showAlert("Errore", "Servizio chat non disponibile", Alert.AlertType.ERROR);
            return;
        }
        
        if (currentUser == null) {
            showAlert("Errore", "Utente non autenticato", Alert.AlertType.ERROR);
            return;
        }
        
        try {
            String chatId = privateChatService.generateChatLink(currentUser.getUsername());
            String link = "TINTME-CHAT-INVITE:" + chatId + ":" + currentUser.getUsername();
            chatLinkField.setText(link);
            
            showAlert("Link Generato", 
                     "Condividi questo link con l'utente con cui vuoi chattare!\n\n" +
                     "L'altra persona deve usare questo link per unirsi alla chat.", 
                     Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Errore", "Impossibile generare il link: " + e.getMessage(), Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }
    
    private void copyChatLink() {
        String link = chatLinkField.getText();
        if (!link.isEmpty()) {
            javafx.scene.input.Clipboard clipboard = javafx.scene.input.Clipboard.getSystemClipboard();
            javafx.scene.input.ClipboardContent content = new javafx.scene.input.ClipboardContent();
            content.putString(link);
            clipboard.setContent(content);
            
            showAlert("Copiato", "Link copiato negli appunti!", Alert.AlertType.INFORMATION);
        }
    }
    
    private void joinChat() {
        String link = joinChatField.getText().trim();
        
        if (link.isEmpty()) {
            showAlert("Errore", "Inserisci un link di invito", Alert.AlertType.ERROR);
            return;
        }
        
        if (!link.startsWith("TINTME-CHAT-INVITE:")) {
            showAlert("Errore", "Link non valido", Alert.AlertType.ERROR);
            return;
        }
        
        String[] parts = link.split(":");
        if (parts.length != 3) {
            showAlert("Errore", "Formato link non valido", Alert.AlertType.ERROR);
            return;
        }
        
        String chatId = parts[1];
        String inviterUsername = parts[2];
        
        if (inviterUsername.equals(currentUser.getUsername())) {
            showAlert("Errore", "Non puoi accettare il tuo stesso invito!", Alert.AlertType.ERROR);
            return;
        }
        
        tintmePrivateChatApp newChat = privateChatService.acceptChatInvite(
            chatId, 
            inviterUsername, 
            currentUser.getUsername()
        );
        
        joinChatField.clear();
        loadContacts();
        
        showAlert("Successo", 
                 "Chat creata con successo con " + inviterUsername + "!", 
                 Alert.AlertType.INFORMATION);
    }
    
    /**
     * Segnala la chat corrente
     */
    private void reportChat(tintmeChatReport.ReportType reportType) {
        if (currentChat == null) {
            showAlert("Errore", "Nessuna chat selezionata", Alert.AlertType.ERROR);
            return;
        }
        
        if (moderationService == null) {
            showAlert("Errore", "Servizio di moderazione non disponibile", Alert.AlertType.ERROR);
            return;
        }
        
        String reportedUser = privateChatService.getOtherUser(currentChat, currentUser.getUsername());
        
        // Crea un dialogo per il motivo della segnalazione
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Segnala Chat");
        dialog.setHeaderText("Stai segnalando la chat con " + reportedUser);
        dialog.setContentText("Descrivi il motivo della segnalazione:");
        
        dialog.showAndWait().ifPresent(reason -> {
            // Invia la segnalazione
            tintmeChatReport report = moderationService.reportPrivateChat(
                currentUser.getUsername(),
                currentChat.getChatId(),
                reportedUser,
                reason,
                reportType
            );
            
            // Avvia la revisione automatica
            moderationService.reviewPrivateChatReport(report.getId());
            
            showAlert("Segnalazione Inviata", 
                     "La tua segnalazione è stata inviata al bot moderatore.\n\n" +
                     "Il sistema analizzerà automaticamente i messaggi della chat.\n" +
                     "Riceverai una notifica con l'esito della revisione.",
                     Alert.AlertType.INFORMATION);
        });
    }
    
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
