package com.tintme.service;

import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class tintmeRecoveryService {
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    // Storage temporaneo per i codici OTP (in produzione usare Redis o database)
    private Map<String, String> otpCodes = new HashMap<>();
    private Map<String, Long> otpExpiry = new HashMap<>();
    
    private static final long OTP_VALIDITY = 5 * 60 * 1000; // 5 minuti
    
    /**
     * Genera e invia un codice OTP via email
     */
    public boolean sendEmailOTP(String email) {
        Optional<tintmeUserApp> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isEmpty()) {
            return false;
        }
        
        String otp = generateOTP();
        otpCodes.put(email, otp);
        otpExpiry.put(email, System.currentTimeMillis() + OTP_VALIDITY);
        
        // Simula invio email
        System.out.println("📧 Email OTP inviato a " + email + ": " + otp);
        System.out.println("⏰ Codice valido per 5 minuti");
        
        // In produzione, qui invieresti una vera email usando JavaMailSender
        
        return true;
    }
    
    /**
     * Genera e invia un codice OTP via SMS
     */
    public boolean sendPhoneOTP(String phoneNumber) {
        Optional<tintmeUserApp> userOpt = userRepository.findByPhoneNumber(phoneNumber);
        
        if (userOpt.isEmpty()) {
            return false;
        }
        
        String otp = generateOTP();
        otpCodes.put(phoneNumber, otp);
        otpExpiry.put(phoneNumber, System.currentTimeMillis() + OTP_VALIDITY);
        
        // Simula invio SMS
        System.out.println("📱 SMS OTP inviato a " + phoneNumber + ": " + otp);
        System.out.println("⏰ Codice valido per 5 minuti");
        
        // In produzione, qui invieresti un vero SMS usando un servizio come Twilio
        
        return true;
    }
    
    /**
     * Verifica un codice OTP
     */
    public boolean verifyOTP(String identifier, String code) {
        if (!otpCodes.containsKey(identifier)) {
            return false;
        }
        
        Long expiry = otpExpiry.get(identifier);
        if (expiry == null || System.currentTimeMillis() > expiry) {
            otpCodes.remove(identifier);
            otpExpiry.remove(identifier);
            return false;
        }
        
        String storedCode = otpCodes.get(identifier);
        return storedCode.equals(code);
    }
    
    /**
     * Resetta la password usando email
     */
    public boolean resetPasswordWithEmail(String email, String otp, String newPassword) {
        if (!verifyOTP(email, otp)) {
            return false;
        }
        
        Optional<tintmeUserApp> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            return false;
        }
        
        tintmeUserApp user = userOpt.get();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        
        // Rimuovi il codice OTP usato
        otpCodes.remove(email);
        otpExpiry.remove(email);
        
        System.out.println("✅ Password resettata per utente: " + user.getUsername());
        
        return true;
    }
    
    /**
     * Resetta la password usando telefono
     */
    public boolean resetPasswordWithPhone(String phoneNumber, String otp, String newPassword) {
        if (!verifyOTP(phoneNumber, otp)) {
            return false;
        }
        
        Optional<tintmeUserApp> userOpt = userRepository.findByPhoneNumber(phoneNumber);
        if (userOpt.isEmpty()) {
            return false;
        }
        
        tintmeUserApp user = userOpt.get();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        
        // Rimuovi il codice OTP usato
        otpCodes.remove(phoneNumber);
        otpExpiry.remove(phoneNumber);
        
        System.out.println("✅ Password resettata per utente: " + user.getUsername());
        
        return true;
    }
    
    /**
     * Genera un codice OTP di 6 cifre
     */
    private String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }
    
    /**
     * Pulisci i codici OTP scaduti
     */
    public void cleanupExpiredOTPs() {
        long now = System.currentTimeMillis();
        otpExpiry.entrySet().removeIf(entry -> entry.getValue() < now);
        otpCodes.keySet().removeIf(key -> !otpExpiry.containsKey(key));
    }
}
