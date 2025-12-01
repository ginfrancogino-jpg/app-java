package com.tintme.desktop;

import com.tintme.model.tintmePost;
import com.tintme.model.tintmeStory;
import com.tintme.model.tintmeUserApp;
import com.tintme.service.tintmeSocialService;
import com.tintme.service.tintmeStoryService;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class SocialController {
    
    @FXML private HBox storiesContainer;
    @FXML private VBox feedContainer;
    @FXML private Button createPostButton;
    @FXML private Button createStoryButton;
    
    @Autowired
    private tintmeSocialService socialService;
    
    @Autowired
    private tintmeStoryService storyService;
    
    private tintmeUserApp currentUser;
    private Stage stage;
    
    @FXML
    public void initialize() {
        createPostButton.setOnAction(event -> handleCreatePost());
        createStoryButton.setOnAction(event -> handleCreateStory());
    }
    
    public void setCurrentUser(tintmeUserApp user) {
        this.currentUser = user;
        loadContent();
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public void setServices(tintmeSocialService socialService, tintmeStoryService storyService) {
        this.socialService = socialService;
        this.storyService = storyService;
    }
    
    private void loadContent() {
        loadStories();
        loadFeed();
    }
    
    private void loadStories() {
        Platform.runLater(() -> {
            storiesContainer.getChildren().clear();
            
            List<tintmeStory> stories = storyService.getActiveStories();
            
            for (tintmeStory story : stories) {
                VBox storyBox = createStoryBox(story);
                storiesContainer.getChildren().add(storyBox);
            }
        });
    }
    
    private VBox createStoryBox(tintmeStory story) {
        VBox box = new VBox(5);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(5));
        box.setStyle("-fx-cursor: hand;");
        
        // Immagine circolare
        ImageView imageView = new ImageView();
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setPreserveRatio(true);
        
        if (story.getMediaPath() != null) {
            try {
                File file = new File(story.getMediaPath());
                if (file.exists()) {
                    imageView.setImage(new Image(file.toURI().toString()));
                }
            } catch (Exception e) {
                // Usa immagine di default
            }
        }
        
        // Username
        Label usernameLabel = new Label(story.getUser().getUsername());
        usernameLabel.setFont(new Font(10));
        
        box.getChildren().addAll(imageView, usernameLabel);
        
        // Click handler
        box.setOnMouseClicked(event -> viewStory(story));
        
        return box;
    }
    
    private void viewStory(tintmeStory story) {
        storyService.viewStory(story.getId());
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Story di " + story.getUser().getUsername());
        alert.setHeaderText(story.getCaption());
        alert.setContentText("Visualizzazioni: " + story.getViews() + "\n" +
                           "Scade: " + story.getExpiresAt().format(DateTimeFormatter.ofPattern("dd/MM HH:mm")));
        alert.showAndWait();
    }
    
    private void loadFeed() {
        Platform.runLater(() -> {
            feedContainer.getChildren().clear();
            
            List<tintmePost> posts = socialService.getAllPosts();
            
            for (tintmePost post : posts) {
                VBox postBox = createPostBox(post);
                feedContainer.getChildren().add(postBox);
            }
        });
    }
    
    private VBox createPostBox(tintmePost post) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-border-color: #ddd; -fx-border-radius: 10; -fx-background-color: white; -fx-background-radius: 10;");
        
        // Header con username e data
        HBox header = new HBox(10);
        header.setAlignment(Pos.CENTER_LEFT);
        
        Label usernameLabel = new Label("👤 " + post.getUser().getUsername());
        usernameLabel.setFont(new Font("System Bold", 14));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label dateLabel = new Label(post.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        dateLabel.setStyle("-fx-text-fill: gray; -fx-font-size: 11;");
        
        header.getChildren().addAll(usernameLabel, spacer, dateLabel);
        
        // Contenuto
        Label contentLabel = new Label(post.getContent());
        contentLabel.setWrapText(true);
        contentLabel.setFont(new Font(13));
        
        // Media (se presente)
        if (post.getMediaPath() != null) {
            ImageView mediaView = new ImageView();
            mediaView.setFitWidth(500);
            mediaView.setPreserveRatio(true);
            
            try {
                File file = new File(post.getMediaPath());
                if (file.exists()) {
                    mediaView.setImage(new Image(file.toURI().toString()));
                    box.getChildren().add(mediaView);
                }
            } catch (Exception e) {
                // Ignora errori di caricamento media
            }
        }
        
        // Footer con like e commenti
        HBox footer = new HBox(15);
        footer.setAlignment(Pos.CENTER_LEFT);
        
        Button likeButton = new Button("❤️ " + post.getLikes());
        likeButton.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        likeButton.setOnAction(event -> handleLike(post, likeButton));
        
        Button commentButton = new Button("💬 " + post.getComments().size());
        commentButton.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        commentButton.setOnAction(event -> handleComment(post));
        
        footer.getChildren().addAll(likeButton, commentButton);
        
        box.getChildren().addAll(header, contentLabel, new Separator(), footer);
        
        return box;
    }
    
    private void handleLike(tintmePost post, Button likeButton) {
        if (post.getLikedBy().contains(currentUser.getUsername())) {
            socialService.unlikePost(post.getId(), currentUser.getUsername());
        } else {
            socialService.likePost(post.getId(), currentUser.getUsername());
        }
        loadFeed(); // Ricarica il feed
    }
    
    private void handleComment(tintmePost post) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Commenta");
        dialog.setHeaderText("Post di " + post.getUser().getUsername());
        dialog.setContentText("Commento:");
        
        dialog.showAndWait().ifPresent(comment -> {
            if (!comment.trim().isEmpty()) {
                socialService.addComment(post.getId(), currentUser.getUsername(), comment);
                loadFeed();
            }
        });
    }
    
    private void handleCreatePost() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Nuovo Post");
        dialog.setHeaderText("Crea un nuovo post");
        
        // Content
        VBox content = new VBox(10);
        content.setPadding(new Insets(20));
        
        TextArea textArea = new TextArea();
        textArea.setPromptText("Cosa stai pensando?");
        textArea.setPrefRowCount(5);
        textArea.setWrapText(true);
        
        Button uploadButton = new Button("📷 Aggiungi Foto/Video");
        final String[] mediaPath = {null};
        final String[] mediaType = {null};
        
        uploadButton.setOnAction(event -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Seleziona Media");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Immagini", "*.png", "*.jpg", "*.jpeg", "*.gif"),
                new FileChooser.ExtensionFilter("Video", "*.mp4", "*.avi", "*.mov")
            );
            
            File file = fileChooser.showOpenDialog(stage);
            if (file != null) {
                mediaPath[0] = file.getAbsolutePath();
                mediaType[0] = file.getName().toLowerCase().endsWith(".mp4") || 
                               file.getName().toLowerCase().endsWith(".avi") || 
                               file.getName().toLowerCase().endsWith(".mov") ? "VIDEO" : "IMAGE";
                uploadButton.setText("✅ Media selezionato");
            }
        });
        
        content.getChildren().addAll(textArea, uploadButton);
        dialog.getDialogPane().setContent(content);
        
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        
        dialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK && !textArea.getText().trim().isEmpty()) {
                socialService.createPost(currentUser, textArea.getText(), mediaPath[0], mediaType[0]);
                loadFeed();
            }
        });
    }
    
    private void handleCreateStory() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleziona Media per Story");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Immagini", "*.png", "*.jpg", "*.jpeg", "*.gif"),
            new FileChooser.ExtensionFilter("Video", "*.mp4", "*.avi", "*.mov")
        );
        
        File file = fileChooser.showOpenDialog(stage);
        
        if (file != null) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Nuova Story");
            dialog.setHeaderText("Aggiungi una didascalia (opzionale)");
            dialog.setContentText("Didascalia:");
            
            String mediaType = file.getName().toLowerCase().endsWith(".mp4") || 
                              file.getName().toLowerCase().endsWith(".avi") || 
                              file.getName().toLowerCase().endsWith(".mov") ? "VIDEO" : "IMAGE";
            
            dialog.showAndWait().ifPresent(caption -> {
                storyService.createStory(currentUser, file.getAbsolutePath(), mediaType, caption);
                loadStories();
                
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Story Creata");
                alert.setHeaderText("✅ La tua story è stata pubblicata!");
                alert.setContentText("La story sarà visibile per 24 ore.");
                alert.showAndWait();
            });
        }
    }
}
