package com.tintme.desktop;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

/**
 * Controller per il quiz JavaFX integrato nell'app desktop
 */
@Component
public class QuizController {

    @FXML private Label totalXpLabel;
    @FXML private Label questionLabel;
    @FXML private Label subjectLabel;
    @FXML private Label difficultyLabel;
    @FXML private Label xpRewardLabel;
    @FXML private Label resultLabel;
    @FXML private Label correctCountLabel;
    @FXML private Label totalCountLabel;
    @FXML private Label sessionXpLabel;
    @FXML private Label levelLabel;
    
    @FXML private RadioButton scolasticaRadio;
    @FXML private RadioButton socialeRadio;
    @FXML private RadioButton option1Radio;
    @FXML private RadioButton option2Radio;
    @FXML private RadioButton option3Radio;
    @FXML private RadioButton option4Radio;
    
    @FXML private Button loadQuestionButton;
    @FXML private Button submitButton;
    
    @FXML private VBox resultBox;
    @FXML private VBox optionsBox;
    
    @FXML private ToggleGroup categoryToggleGroup;
    @FXML private ToggleGroup answerToggleGroup;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    private Map<String, Object> currentQuestion;
    private int correctCount = 0;
    private int totalCount = 0;
    private int sessionXp = 0;

    @FXML
    public void initialize() {
        System.out.println("✅ QuizController inizializzato");
        
        loadQuestionButton.setOnAction(e -> loadNewQuestion());
        submitButton.setOnAction(e -> submitAnswer());
        
        // Abilita submit solo quando una risposta è selezionata
        answerToggleGroup.selectedToggleProperty().addListener((obs, old, newVal) -> {
            submitButton.setDisable(newVal == null);
        });
        
        // Ricarica statistiche utente
        loadUserStats();
    }

    /**
     * Carica una nuova domanda dal server
     */
    private void loadNewQuestion() {
        String category = scolasticaRadio.isSelected() ? "SCOLASTICA" : "SOCIALE";
        
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/quiz/random?category=" + category))
                .GET()
                .build();
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                currentQuestion = objectMapper.readValue(response.body(), Map.class);
                displayQuestion();
            } else {
                showError("Errore nel caricamento della domanda");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showError("Errore di connessione: " + e.getMessage());
        }
    }

    /**
     * Mostra la domanda nell'interfaccia
     */
    private void displayQuestion() {
        Platform.runLater(() -> {
            questionLabel.setText((String) currentQuestion.get("question"));
            subjectLabel.setText("📖 " + currentQuestion.get("subject"));
            difficultyLabel.setText("⭐ " + currentQuestion.get("difficulty"));
            xpRewardLabel.setText("🎁 " + currentQuestion.get("xpReward") + " XP");
            
            option1Radio.setText("1. " + currentQuestion.get("option1"));
            option2Radio.setText("2. " + currentQuestion.get("option2"));
            option3Radio.setText("3. " + currentQuestion.get("option3"));
            option4Radio.setText("4. " + currentQuestion.get("option4"));
            
            // Reset selezione e risultato
            answerToggleGroup.selectToggle(null);
            resultBox.setVisible(false);
            submitButton.setDisable(true);
            
            // Reset stili
            option1Radio.setStyle("");
            option2Radio.setStyle("");
            option3Radio.setStyle("");
            option4Radio.setStyle("");
        });
    }

    /**
     * Invia la risposta al server e mostra il risultato
     */
    private void submitAnswer() {
        if (currentQuestion == null) return;
        
        Toggle selectedToggle = answerToggleGroup.getSelectedToggle();
        if (selectedToggle == null) return;
        
        int userAnswer = 0;
        if (selectedToggle == option1Radio) userAnswer = 1;
        else if (selectedToggle == option2Radio) userAnswer = 2;
        else if (selectedToggle == option3Radio) userAnswer = 3;
        else if (selectedToggle == option4Radio) userAnswer = 4;
        
        try {
            String username = "gabriele"; // Username dell'utente loggato
            
            Map<String, Object> payload = Map.of(
                "questionId", currentQuestion.get("id"),
                "userAnswer", userAnswer,
                "username", username
            );
            
            String jsonPayload = objectMapper.writeValueAsString(payload);
            
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/quiz/answer"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                Map<String, Object> result = objectMapper.readValue(response.body(), Map.class);
                displayResult(result, userAnswer);
            } else {
                showError("Errore nella validazione della risposta");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showError("Errore: " + e.getMessage());
        }
    }

    /**
     * Mostra il risultato della risposta
     */
    private void displayResult(Map<String, Object> result, int userAnswer) {
        Platform.runLater(() -> {
            boolean isCorrect = (Boolean) result.get("correct");
            int correctAnswer = (Integer) result.get("correctAnswer");
            String message = (String) result.get("message");
            
            totalCount++;
            totalCountLabel.setText(String.valueOf(totalCount));
            
            if (isCorrect) {
                correctCount++;
                correctCountLabel.setText(String.valueOf(correctCount));
                
                int xpEarned = (Integer) result.get("xpEarned");
                sessionXp += xpEarned;
                sessionXpLabel.setText(String.valueOf(sessionXp));
                
                resultLabel.setText("✅ " + message);
                resultLabel.setStyle("-fx-text-fill: #28a745; -fx-font-weight: bold;");
                
                // Evidenzia risposta corretta in verde
                highlightOption(userAnswer, "-fx-background-color: #d4edda; -fx-border-color: #28a745;");
                
                // Aggiorna livello
                if (result.containsKey("newLevel")) {
                    levelLabel.setText("Lv " + result.get("newLevel"));
                }
            } else {
                resultLabel.setText("❌ " + message + "\n✅ Risposta corretta: " + correctAnswer);
                resultLabel.setStyle("-fx-text-fill: #dc3545; -fx-font-weight: bold;");
                
                // Evidenzia risposta sbagliata in rosso e corretta in verde
                highlightOption(userAnswer, "-fx-background-color: #f8d7da; -fx-border-color: #dc3545;");
                highlightOption(correctAnswer, "-fx-background-color: #d4edda; -fx-border-color: #28a745;");
            }
            
            resultBox.setVisible(true);
            submitButton.setDisable(true);
            
            // Ricarica statistiche utente
            loadUserStats();
        });
    }

    /**
     * Evidenzia un'opzione con uno stile specifico
     */
    private void highlightOption(int optionNumber, String style) {
        switch (optionNumber) {
            case 1 -> option1Radio.setStyle(style);
            case 2 -> option2Radio.setStyle(style);
            case 3 -> option3Radio.setStyle(style);
            case 4 -> option4Radio.setStyle(style);
        }
    }

    /**
     * Carica le statistiche dell'utente dal server
     */
    private void loadUserStats() {
        try {
            String username = "gabriele"; // Username dell'utente loggato
            
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/xp/api/stats/" + username))
                .GET()
                .build();
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() == 200) {
                Map<String, Object> stats = objectMapper.readValue(response.body(), Map.class);
                
                Platform.runLater(() -> {
                    totalXpLabel.setText("XP Totali: " + stats.get("totalXp"));
                    levelLabel.setText("Lv " + stats.get("level"));
                });
            }
        } catch (Exception e) {
            // Ignora errori silenziosamente
        }
    }

    /**
     * Mostra un messaggio di errore
     */
    private void showError(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Errore Quiz");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}
