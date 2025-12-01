/*
 * Copyright © 2025 Gabriele. All Rights Reserved.
 * 
 * TINTME™ - Session Manager
 * Proprietary and Confidential
 * 
 * Domain: https://www.tintme.com
 * Contact: gabriele@tintme.com
 */

package com.tintme.util;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * Gestisce la persistenza della sessione utente
 * Salva le credenziali in modo sicuro per l'auto-login
 */
public class SessionManager {
    
    private static final String SESSION_DIR = System.getProperty("user.home") + "/.tintme";
    private static final String SESSION_FILE = SESSION_DIR + "/session.dat";
    private static final String ENCRYPTION_KEY = "TintmeKey1234567"; // Esattamente 16 byte per AES
    
    /**
     * Salva la sessione utente in modo persistente
     */
    public static void saveSession(String username, String password, boolean rememberMe) {
        if (!rememberMe) {
            clearSession();
            return;
        }
        
        try {
            // Crea directory se non esiste
            Files.createDirectories(Paths.get(SESSION_DIR));
            
            Properties props = new Properties();
            props.setProperty("username", encrypt(username));
            props.setProperty("password", encrypt(password));
            props.setProperty("timestamp", String.valueOf(System.currentTimeMillis()));
            props.setProperty("rememberMe", "true");
            
            try (FileOutputStream out = new FileOutputStream(SESSION_FILE)) {
                props.store(out, "Tintme Session Data - DO NOT EDIT");
            }
            
            // Imposta file come nascosto e non leggibile da altri
            File sessionFile = new File(SESSION_FILE);
            sessionFile.setReadable(false, false);
            sessionFile.setReadable(true, true);
            sessionFile.setWritable(false, false);
            sessionFile.setWritable(true, true);
            
        } catch (Exception e) {
            System.err.println("Errore nel salvataggio della sessione: " + e.getMessage());
        }
    }
    
    /**
     * Carica la sessione salvata
     * @return Array [username, password] o null se non c'è sessione
     */
    public static String[] loadSession() {
        File sessionFile = new File(SESSION_FILE);
        if (!sessionFile.exists()) {
            return null;
        }
        
        try {
            Properties props = new Properties();
            try (FileInputStream in = new FileInputStream(SESSION_FILE)) {
                props.load(in);
            }
            
            String rememberMe = props.getProperty("rememberMe", "false");
            if (!rememberMe.equals("true")) {
                return null;
            }
            
            // Verifica che la sessione non sia troppo vecchia (30 giorni)
            String timestampStr = props.getProperty("timestamp", "0");
            long timestamp = Long.parseLong(timestampStr);
            long now = System.currentTimeMillis();
            long thirtyDaysInMillis = 30L * 24 * 60 * 60 * 1000;
            
            if (now - timestamp > thirtyDaysInMillis) {
                clearSession();
                return null;
            }
            
            String username = decrypt(props.getProperty("username"));
            String password = decrypt(props.getProperty("password"));
            
            return new String[]{username, password};
            
        } catch (Exception e) {
            System.err.println("Errore nel caricamento della sessione: " + e.getMessage());
            clearSession();
            return null;
        }
    }
    
    /**
     * Cancella la sessione salvata
     */
    public static void clearSession() {
        try {
            File sessionFile = new File(SESSION_FILE);
            if (sessionFile.exists()) {
                sessionFile.delete();
            }
        } catch (Exception e) {
            System.err.println("Errore nella cancellazione della sessione: " + e.getMessage());
        }
    }
    
    /**
     * Verifica se esiste una sessione salvata
     */
    public static boolean hasSession() {
        return new File(SESSION_FILE).exists();
    }
    
    /**
     * Cripta una stringa usando AES
     */
    private static String encrypt(String value) throws Exception {
        SecretKeySpec key = new SecretKeySpec(ENCRYPTION_KEY.getBytes("UTF-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] encrypted = cipher.doFinal(value.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(encrypted);
    }
    
    /**
     * Decripta una stringa criptata con AES
     */
    private static String decrypt(String encrypted) throws Exception {
        SecretKeySpec key = new SecretKeySpec(ENCRYPTION_KEY.getBytes("UTF-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encrypted));
        return new String(decrypted, "UTF-8");
    }
    
    /**
     * Aggiorna il timestamp della sessione (per estendere la validità)
     */
    public static void refreshSession() {
        File sessionFile = new File(SESSION_FILE);
        if (!sessionFile.exists()) {
            return;
        }
        
        try {
            Properties props = new Properties();
            try (FileInputStream in = new FileInputStream(SESSION_FILE)) {
                props.load(in);
            }
            
            props.setProperty("timestamp", String.valueOf(System.currentTimeMillis()));
            
            try (FileOutputStream out = new FileOutputStream(SESSION_FILE)) {
                props.store(out, "Tintme Session Data - DO NOT EDIT");
            }
        } catch (Exception e) {
            System.err.println("Errore nell'aggiornamento della sessione: " + e.getMessage());
        }
    }
}
