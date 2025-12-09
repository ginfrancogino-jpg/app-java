package com.tintme.desktop;

import javafx.fxml.FXML;
import javafx.scene.web.WebView;
import javafx.scene.web.WebEngine;
import org.springframework.stereotype.Component;

@Component
public class WebViewController {
    
    @FXML
    private WebView webView;
    
    private WebEngine webEngine;
    
    @FXML
    public void initialize() {
        if (webView != null) {
            webEngine = webView.getEngine();
            webEngine.setJavaScriptEnabled(true);
        }
    }
    
    /**
     * Carica una URL nella WebView
     */
    public void loadUrl(String url) {
        if (webEngine != null) {
            webEngine.load(url);
        }
    }
    
    /**
     * Carica contenuto HTML diretto nella WebView
     */
    public void loadContent(String htmlContent) {
        if (webEngine != null) {
            webEngine.loadContent(htmlContent);
        }
    }
    
    /**
     * Naviga indietro nella cronologia
     */
    public void goBack() {
        if (webEngine != null && webEngine.getHistory().getCurrentIndex() > 0) {
            webEngine.getHistory().go(-1);
        }
    }
    
    /**
     * Naviga avanti nella cronologia
     */
    public void goForward() {
        if (webEngine != null) {
            webEngine.getHistory().go(1);
        }
    }
    
    /**
     * Ricarica la pagina corrente
     */
    public void reload() {
        if (webEngine != null) {
            webEngine.reload();
        }
    }
}
