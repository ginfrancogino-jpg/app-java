/*
 * Copyright © 2025 Gabriele. All Rights Reserved.
 * 
 * TINTME™ - AI Moderation Service
 * Proprietary and Confidential
 * 
 * This AI moderation system contains proprietary algorithms and methodologies.
 * Patent Pending - DO NOT COPY, MODIFY, OR DISTRIBUTE
 * 
 * Domain: https://www.tintme.com
 * Contact: gabriele@tintme.com
 */

package com.tintme.service;

import com.tintme.model.*;
import com.tintme.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class tintmeModerationService {
    
    private final tintmeWarningRepository warningRepository;
    private final tintmeUserBanRepository banRepository;
    private final tintmeChatReportRepository reportRepository;
    private final tintmePrivateMessageRepository privateMessageRepository;
    
    // Parole vietate e pattern per il rilevamento automatico
    private final Set<String> bannedWords;
    private final List<Pattern> hateSpeechPatterns;
    
    public tintmeModerationService(tintmeWarningRepository warningRepository,
                                   tintmeUserBanRepository banRepository,
                                   tintmeChatReportRepository reportRepository,
                                   tintmePrivateMessageRepository privateMessageRepository) {
        this.warningRepository = warningRepository;
        this.banRepository = banRepository;
        this.reportRepository = reportRepository;
        this.privateMessageRepository = privateMessageRepository;
        
        // Inizializza liste di parole vietate
        this.bannedWords = initializeBannedWords();
        this.hateSpeechPatterns = initializeHateSpeechPatterns();
    }
    
    /**
     * Analizza un messaggio per contenuti inappropriati
     */
    public ModerationResult analyzeMessage(String username, String content) {
        String lowerContent = content.toLowerCase();
        ModerationResult result = new ModerationResult();
        result.setAllowed(true);
        
        // Controlla se l'utente è bannato
        if (isUserBanned(username)) {
            result.setAllowed(false);
            result.setReason("Utente bannato");
            result.setSeverity(tintmeWarning.WarningSeverity.CRITICAL);
            return result;
        }
        
        // Analizza il contenuto
        tintmeWarning.WarningSeverity severity = detectSeverity(lowerContent);
        
        if (severity != null) {
            result.setAllowed(false);
            result.setSeverity(severity);
            result.setReason(generateReason(lowerContent, severity));
            
            // Registra l'avvertimento
            handleWarning(username, content, severity, result.getReason());
        }
        
        return result;
    }
    
    /**
     * Rileva la gravità del contenuto
     */
    private tintmeWarning.WarningSeverity detectSeverity(String content) {
        // Controlla pattern di odio razziale/discriminazione (CRITICAL)
        for (Pattern pattern : hateSpeechPatterns) {
            if (pattern.matcher(content).find()) {
                return tintmeWarning.WarningSeverity.CRITICAL;
            }
        }
        
        // Controlla parole vietate gravi (HIGH)
        String[] words = content.split("\\s+");
        int severeCount = 0;
        int moderateCount = 0;
        
        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z0-9àèéìòù]", "").toLowerCase();
            if (bannedWords.contains(word)) {
                if (isVeryOffensive(word)) {
                    severeCount++;
                } else {
                    moderateCount++;
                }
            }
        }
        
        if (severeCount >= 2) return tintmeWarning.WarningSeverity.CRITICAL;
        if (severeCount >= 1) return tintmeWarning.WarningSeverity.HIGH;
        if (moderateCount >= 3) return tintmeWarning.WarningSeverity.MEDIUM;
        if (moderateCount >= 1) return tintmeWarning.WarningSeverity.LOW;
        
        return null;
    }
    
    /**
     * Gestisce gli avvertimenti e applica sanzioni se necessario
     */
    private void handleWarning(String username, String content, 
                               tintmeWarning.WarningSeverity severity, String reason) {
        // Salva l'avvertimento
        tintmeWarning warning = new tintmeWarning(username, reason, content, severity);
        warningRepository.save(warning);
        
        // Conta gli avvertimenti recenti (ultime 24 ore)
        LocalDateTime last24Hours = LocalDateTime.now().minusHours(24);
        List<tintmeWarning> recentWarnings = warningRepository
            .findByUsernameAndTimestampAfter(username, last24Hours);
        
        // Calcola i punti di gravità
        int severityPoints = calculateSeverityPoints(recentWarnings);
        
        // Applica sanzioni in base ai punti
        if (severity == tintmeWarning.WarningSeverity.CRITICAL || severityPoints >= 10) {
            // Ban permanente per contenuti estremamente gravi
            applyBan(username, "Contenuti gravemente inappropriati", tintmeUserBan.BanType.PERMANENT);
        } else if (severityPoints >= 7 || recentWarnings.size() >= 5) {
            // Ban di 7 giorni
            applyBan(username, "Violazioni ripetute delle regole", tintmeUserBan.BanType.TIMEOUT_7D);
        } else if (severityPoints >= 5 || recentWarnings.size() >= 3) {
            // Timeout di 24 ore
            applyBan(username, "Terzo avvertimento - timeout 24 ore", tintmeUserBan.BanType.TIMEOUT_24H);
        } else if (severityPoints >= 3) {
            // Timeout di 1 ora
            applyBan(username, "Secondo avvertimento - timeout 1 ora", tintmeUserBan.BanType.TIMEOUT_1H);
        }
    }
    
    /**
     * Calcola i punti di gravità degli avvertimenti
     */
    private int calculateSeverityPoints(List<tintmeWarning> warnings) {
        int points = 0;
        for (tintmeWarning warning : warnings) {
            switch (warning.getSeverity()) {
                case CRITICAL: points += 5; break;
                case HIGH: points += 3; break;
                case MEDIUM: points += 2; break;
                case LOW: points += 1; break;
            }
        }
        return points;
    }
    
    /**
     * Applica un ban all'utente
     */
    private void applyBan(String username, String reason, tintmeUserBan.BanType banType) {
        // Disattiva eventuali ban precedenti
        banRepository.findByUsernameAndActiveTrue(username).ifPresent(ban -> {
            ban.setActive(false);
            banRepository.save(ban);
        });
        
        // Crea nuovo ban
        tintmeUserBan ban = new tintmeUserBan(username, reason, banType);
        banRepository.save(ban);
    }
    
    /**
     * Controlla se un utente è bannato
     */
    public boolean isUserBanned(String username) {
        Optional<tintmeUserBan> activeBan = banRepository.findByUsernameAndActiveTrue(username);
        
        if (activeBan.isPresent()) {
            tintmeUserBan ban = activeBan.get();
            
            // Controlla se il ban è scaduto
            if (ban.isExpired()) {
                ban.setActive(false);
                banRepository.save(ban);
                return false;
            }
            
            return true;
        }
        
        return false;
    }
    
    /**
     * Segnala una chat privata
     */
    public tintmeChatReport reportPrivateChat(String reporterUsername, String chatId, 
                                              String reportedUser, String reason,
                                              tintmeChatReport.ReportType reportType) {
        tintmeChatReport report = new tintmeChatReport(
            reporterUsername, chatId, reportedUser, reason, reportType
        );
        return reportRepository.save(report);
    }
    
    /**
     * Analizza una chat privata segnalata
     */
    public void reviewPrivateChatReport(Long reportId) {
        Optional<tintmeChatReport> reportOpt = reportRepository.findById(reportId);
        if (!reportOpt.isPresent()) {
            return;
        }
        
        tintmeChatReport report = reportOpt.get();
        report.setStatus(tintmeChatReport.ReportStatus.REVIEWING);
        reportRepository.save(report);
        
        // Recupera i messaggi della chat
        List<tintmePrivateMessage> messages = privateMessageRepository
            .findAllByChatIdOrderByTimestampAsc(report.getReportedChatId());
        
        // Analizza i messaggi
        int violations = 0;
        tintmeWarning.WarningSeverity maxSeverity = null;
        
        for (tintmePrivateMessage msg : messages) {
            if (msg.getSender().equals(report.getReportedUser())) {
                tintmeWarning.WarningSeverity severity = detectSeverity(msg.getContent().toLowerCase());
                if (severity != null) {
                    violations++;
                    if (maxSeverity == null || severity.ordinal() > maxSeverity.ordinal()) {
                        maxSeverity = severity;
                    }
                }
            }
        }
        
        // Applica sanzioni se trovate violazioni
        if (violations > 0 && maxSeverity != null) {
            report.setStatus(tintmeChatReport.ReportStatus.RESOLVED);
            report.setReviewedAt(LocalDateTime.now());
            report.setReviewNotes("Trovate " + violations + " violazioni. Gravità: " + maxSeverity);
            
            // Applica avvertimento o ban
            handleWarning(report.getReportedUser(), 
                         "Violazioni in chat privata", 
                         maxSeverity, 
                         "Chat privata segnalata con contenuti inappropriati");
        } else {
            report.setStatus(tintmeChatReport.ReportStatus.DISMISSED);
            report.setReviewedAt(LocalDateTime.now());
            report.setReviewNotes("Nessuna violazione trovata");
        }
        
        reportRepository.save(report);
    }
    
    /**
     * Ottieni gli avvertimenti di un utente
     */
    public List<tintmeWarning> getUserWarnings(String username) {
        return warningRepository.findByUsernameOrderByTimestampDesc(username);
    }
    
    /**
     * Ottieni il ban attivo di un utente
     */
    public Optional<tintmeUserBan> getActiveBan(String username) {
        return banRepository.findByUsernameAndActiveTrue(username);
    }
    
    /**
     * Inizializza le parole vietate
     */
    private Set<String> initializeBannedWords() {
        Set<String> words = new HashSet<>();
        // Parole offensive generiche
        words.addAll(Arrays.asList(
            "idiota", "stupido", "cretino", "imbecille", "deficiente"
        ));
        // Nota: In produzione, questa lista sarebbe molto più completa
        return words;
    }
    
    /**
     * Inizializza i pattern per discorsi d'odio
     */
    private List<Pattern> initializeHateSpeechPatterns() {
        List<Pattern> patterns = new ArrayList<>();
        
        // Pattern per discriminazione razziale/etnica
        patterns.add(Pattern.compile("(odio|odiare)\\s+(i|gli|le)\\s+\\w+", Pattern.CASE_INSENSITIVE));
        patterns.add(Pattern.compile("(tutti|tutte)\\s+(i|gli|le)\\s+\\w+\\s+(sono|dovrebbero)", Pattern.CASE_INSENSITIVE));
        
        // Pattern per minacce
        patterns.add(Pattern.compile("(ti|vi)\\s+(uccid|ammazzo|faccio fuori)", Pattern.CASE_INSENSITIVE));
        patterns.add(Pattern.compile("(voglio|vado a)\\s+(picchiar|menare|pestare)", Pattern.CASE_INSENSITIVE));
        
        return patterns;
    }
    
    /**
     * Determina se una parola è molto offensiva
     */
    private boolean isVeryOffensive(String word) {
        // Parole considerate molto offensive
        return false; // In produzione, implementare logica reale
    }
    
    /**
     * Genera la ragione dell'avvertimento
     */
    private String generateReason(String content, tintmeWarning.WarningSeverity severity) {
        switch (severity) {
            case CRITICAL:
                return "Contenuto gravemente inappropriato: discorso d'odio, razzismo o minacce";
            case HIGH:
                return "Linguaggio fortemente offensivo o discriminatorio";
            case MEDIUM:
                return "Linguaggio offensivo ripetuto";
            case LOW:
                return "Linguaggio inappropriato";
            default:
                return "Violazione delle regole della community";
        }
    }
    
    /**
     * Classe per il risultato della moderazione
     */
    public static class ModerationResult {
        private boolean allowed;
        private String reason;
        private tintmeWarning.WarningSeverity severity;
        
        public boolean isAllowed() {
            return allowed;
        }
        
        public void setAllowed(boolean allowed) {
            this.allowed = allowed;
        }
        
        public String getReason() {
            return reason;
        }
        
        public void setReason(String reason) {
            this.reason = reason;
        }
        
        public tintmeWarning.WarningSeverity getSeverity() {
            return severity;
        }
        
        public void setSeverity(tintmeWarning.WarningSeverity severity) {
            this.severity = severity;
        }
    }
}
