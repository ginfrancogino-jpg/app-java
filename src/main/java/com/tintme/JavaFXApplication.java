package com.tintme;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.example.tintme"})
public class JavaFXApplication extends Application {
    
    private ConfigurableApplicationContext springContext;
    private Parent rootNode;

    @Override
    public void init() throws Exception {
        // Avvia Spring Boot in background
        springContext = SpringApplication.run(tintmeApp.class);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carica la schermata di login
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        loader.setControllerFactory(springContext::getBean);
        rootNode = loader.load();
        
        Scene scene = new Scene(rootNode, 1920, 1080);
        scene.getStylesheets().add(getClass().getResource("/css/javafx-styles.css").toExternalForm());
        
        primaryStage.setTitle("TINTME - Desktop App");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.setFullScreen(false);
        primaryStage.setOnCloseRequest(event -> {
            Platform.exit();
            springContext.close();
        });
        primaryStage.show();
    }

    @Override
    public void stop() throws Exception {
        springContext.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
