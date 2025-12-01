package com.tintme.desktop;

import com.tintme.model.tintmeUserApp;
import com.tintme.model.tintmeVideoCall;
import com.tintme.repository.tintmeUserRepositoryApp;
import com.tintme.service.tintmeCallService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Component
public class CallsController {
    
    @FXML private TextField searchUserField;
    @FXML private Button searchButton;
    @FXML private ListView<String> usersListView;
    @FXML private Label selectedUserLabel;
    @FXML private Label userStatusLabel;
    @FXML private Button audioCallButton;
    @FXML private Button videoCallButton;
    @FXML private ListView<HBox> callHistoryListView;
    @FXML private Label statusLabel;
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    @Autowired
    private tintmeCallService callService;
    
    private tintmeUserApp currentUser;
    private tintmeUserApp selectedUser;
    private ObservableList<String> users = FXCollections.observableArrayList();
    private ObservableList<HBox> callHistory = FXCollections.observableArrayList();
    
    @FXML
    public void initialize() {
        usersListView.setItems(users);
        callHistoryListView.setItems(callHistory);
        
        searchButton.setOnAction(event -> handleSearchUsers());
        audioCallButton.setOnAction(event -> handleAudioCall());
        videoCallButton.setOnAction(event -> handleVideoCall());
        
        usersListView.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> handleUserSelection(newValue)
        );
        
        loadUsers();
    }
    
    public void setCurrentUser(tintmeUserApp user) {
        this.currentUser = user;
        loadCallHistory();
    }
    
    public void setServices(tintmeUserRepositoryApp userRepository, tintmeCallService callService) {
        this.userRepository = userRepository;
        this.callService = callService;
    }
    
    private void loadUsers() {
        Platform.runLater(() -> {
            users.clear();
            if (userRepository == null) {
                System.err.println("⚠️ UserRepository non disponibile in CallsController");
                return;
            }
            List<tintmeUserApp> allUsers = userRepository.findAll();
            
            for (tintmeUserApp user : allUsers) {
                if (currentUser != null && !user.getId().equals(currentUser.getId())) {
                    users.add(user.getUsername());
                }
            }
        });
    }
    
    private void handleSearchUsers() {
        String searchTerm = searchUserField.getText().trim().toLowerCase();
        
        if (searchTerm.isEmpty()) {
            loadUsers();
            return;
        }
        
        Platform.runLater(() -> {
            users.clear();
            List<tintmeUserApp> allUsers = userRepository.findAll();
            
            for (tintmeUserApp user : allUsers) {
                if (currentUser != null && 
                    !user.getId().equals(currentUser.getId()) &&
                    user.getUsername().toLowerCase().contains(searchTerm)) {
                    users.add(user.getUsername());
                }
            }
        });
    }
    
    private void handleUserSelection(String username) {
        if (username == null) return;
        
        Optional<tintmeUserApp> userOpt = userRepository.findByUsername(username);
        
        if (userOpt.isPresent()) {
            selectedUser = userOpt.get();
            selectedUserLabel.setText("👤 " + username);
            userStatusLabel.setText("Online • Disponibile");
            
            audioCallButton.setDisable(false);
            videoCallButton.setDisable(false);
            
            statusLabel.setText("Utente selezionato: " + username);
        }
    }
    
    private void handleAudioCall() {
        if (selectedUser == null) return;
        
        // Inizia la chiamata audio
        tintmeVideoCall call = callService.initiateCall(currentUser, selectedUser, "AUDIO");
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Chiamata Audio");
        alert.setHeaderText("Chiamata in corso...");
        alert.setContentText("Chiamata audio a " + selectedUser.getUsername() + "\n\n" +
                           "🎙️ Microfono: Attivo\n" +
                           "📞 Stato: In attesa di risposta...\n" +
                           "Room ID: " + call.getRoomId() + "\n\n" +
                           "⚠️ Nota: In una versione completa, questa sarebbe una vera chiamata WebRTC.");
        
        ButtonType endCall = new ButtonType("Termina Chiamata", ButtonBar.ButtonData.OK_DONE);
        alert.getButtonTypes().setAll(endCall);
        
        alert.showAndWait().ifPresent(response -> {
            callService.endCall(call.getId());
            loadCallHistory();
            statusLabel.setText("Chiamata terminata con " + selectedUser.getUsername());
        });
    }
    
    private void handleVideoCall() {
        if (selectedUser == null) return;
        
        // Inizia la videochiamata
        tintmeVideoCall call = callService.initiateCall(currentUser, selectedUser, "VIDEO");
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Videochiamata");
        alert.setHeaderText("Videochiamata in corso...");
        alert.setContentText("Videochiamata con " + selectedUser.getUsername() + "\n\n" +
                           "📹 Videocamera: Attiva\n" +
                           "🎙️ Microfono: Attivo\n" +
                           "📞 Stato: In attesa di risposta...\n" +
                           "Room ID: " + call.getRoomId() + "\n\n" +
                           "⚠️ Nota: In una versione completa, questa sarebbe una vera videochiamata WebRTC " +
                           "con streaming video/audio in tempo reale.");
        
        ButtonType endCall = new ButtonType("Termina Chiamata", ButtonBar.ButtonData.OK_DONE);
        alert.getButtonTypes().setAll(endCall);
        
        alert.showAndWait().ifPresent(response -> {
            callService.endCall(call.getId());
            loadCallHistory();
            statusLabel.setText("Videochiamata terminata con " + selectedUser.getUsername());
        });
    }
    
    private void loadCallHistory() {
        if (currentUser == null) return;
        
        Platform.runLater(() -> {
            callHistory.clear();
            List<tintmeVideoCall> calls = callService.getUserCalls(currentUser);
            
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            
            for (tintmeVideoCall call : calls) {
                HBox callBox = createCallHistoryBox(call, formatter);
                callHistory.add(callBox);
            }
        });
    }
    
    private HBox createCallHistoryBox(tintmeVideoCall call, DateTimeFormatter formatter) {
        HBox box = new HBox(10);
        box.setStyle("-fx-padding: 10; -fx-background-color: #f5f5f5; -fx-background-radius: 5;");
        
        String icon = "AUDIO".equals(call.getCallType()) ? "📞" : "📹";
        String otherUser = call.getCaller().getId().equals(currentUser.getId()) ? 
                          call.getReceiver().getUsername() : call.getCaller().getUsername();
        String direction = call.getCaller().getId().equals(currentUser.getId()) ? "→" : "←";
        
        String status = "";
        switch (call.getStatus()) {
            case "ENDED": status = "✅ Completata"; break;
            case "REJECTED": status = "❌ Rifiutata"; break;
            case "MISSED": status = "⏭️ Persa"; break;
            default: status = "⏳ " + call.getStatus();
        }
        
        String duration = call.getDuration() != null ? 
                         formatDuration(call.getDuration()) : "-";
        
        Label infoLabel = new Label(String.format("%s %s %s | %s | %s | %s", 
                                                  icon, direction, otherUser, 
                                                  status, duration,
                                                  call.getStartTime().format(formatter)));
        
        box.getChildren().add(infoLabel);
        
        return box;
    }
    
    private String formatDuration(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%d:%02d", minutes, secs);
    }
}
