package com.tintme.service;

import com.tintme.repository.*;
import com.tintme.model.tintmeUserApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class tintmeDataResetService {
    
    @Autowired
    private tintmeUserRepositoryApp userRepository;
    
    @Autowired
    private tintmeMessageRepository messageRepository;
    
    @Autowired
    private tintmePrivateMessageRepository privateMessageRepository;
    
    @Autowired
    private tintmeVulnerabilityShareRepositoryApp vulnerabilityRepository;
    
    @Autowired
    private tintmeCreativeContentRepositoryApp creativeRepository;
    
    @Autowired
    private tintmeKindnessMessageRepositoryApp kindnessRepository;
    
    @Autowired
    private tintmeQuizScoreRepositoryApp quizScoreRepository;
    
    /**
     * Azzera tutti i livelli e XP degli utenti
     */
    @Transactional
    public void resetAllUserLevels() {
        List<tintmeUserApp> users = userRepository.findAll();
        for (tintmeUserApp user : users) {
            user.setLevel(1);
            user.setExperiencePoints(0);
            user.setCurrentLevelXp(0);
        }
        userRepository.saveAll(users);
        System.out.println("✅ Azzerati livelli e XP di " + users.size() + " utenti");
    }
    
    /**
     * Elimina tutti i messaggi della chat pubblica
     */
    @Transactional
    public void deleteAllPublicMessages() {
        long count = messageRepository.count();
        messageRepository.deleteAll();
        System.out.println("✅ Eliminati " + count + " messaggi dalla chat pubblica");
    }
    
    /**
     * Elimina tutti i messaggi privati
     */
    @Transactional
    public void deleteAllPrivateMessages() {
        long count = privateMessageRepository.count();
        privateMessageRepository.deleteAll();
        System.out.println("✅ Eliminati " + count + " messaggi privati");
    }
    
    /**
     * Elimina tutte le condivisioni di vulnerabilità
     */
    @Transactional
    public void deleteAllVulnerabilityShares() {
        long count = vulnerabilityRepository.count();
        vulnerabilityRepository.deleteAll();
        System.out.println("✅ Eliminati " + count + " post di vulnerabilità");
    }
    
    /**
     * Elimina tutti i contenuti creativi
     */
    @Transactional
    public void deleteAllCreativeContent() {
        long count = creativeRepository.count();
        creativeRepository.deleteAll();
        System.out.println("✅ Eliminati " + count + " contenuti creativi");
    }
    
    /**
     * Elimina tutti i messaggi di gentilezza
     */
    @Transactional
    public void deleteAllKindnessMessages() {
        long count = kindnessRepository.count();
        kindnessRepository.deleteAll();
        System.out.println("✅ Eliminati " + count + " messaggi di gentilezza");
    }
    
    /**
     * Elimina tutti i punteggi dei quiz
     */
    @Transactional
    public void deleteAllQuizScores() {
        long count = quizScoreRepository.count();
        quizScoreRepository.deleteAll();
        System.out.println("✅ Eliminati " + count + " punteggi quiz");
    }
    
    /**
     * Reset completo: azzera livelli e elimina tutti i contenuti
     */
    @Transactional
    public void fullReset() {
        System.out.println("🔄 Inizio reset completo...");
        
        resetAllUserLevels();
        deleteAllPublicMessages();
        deleteAllPrivateMessages();
        deleteAllVulnerabilityShares();
        deleteAllCreativeContent();
        deleteAllKindnessMessages();
        deleteAllQuizScores();
        
        System.out.println("✅ Reset completo completato!");
    }
}
