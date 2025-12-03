package com.tintme.service;

import com.tintme.model.tintmeQuestion;
import com.tintme.model.tintmeQuestion.QuestionCategory;
import com.tintme.model.tintmeQuizScore;
import com.tintme.model.tintmeUserApp;
import com.tintme.repository.tintmeQuestionRepositoryApp;
import com.tintme.repository.tintmeQuizScoreRepositoryApp;
import com.tintme.repository.tintmeUserRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Servizio per gestire quiz e domande a risposta multipla
 * Integrato con il sistema XP per ricompense automatiche
 */
@Service
public class tintmeQuizService {

    @Autowired
    private tintmeQuestionRepositoryApp questionRepository;

    @Autowired
    private tintmeUserRepositoryApp userRepository;

    @Autowired
    private tintmeQuizScoreRepositoryApp quizScoreRepository;

    @Autowired
    private tintmeExperienceService experienceService;

    private final Random random = new Random();

    /**
     * Recupera una domanda random per categoria
     */
    public tintmeQuestion getRandomQuestion(QuestionCategory category) {
        List<tintmeQuestion> questions = questionRepository.findRandomByCategory(category.name(), 1);
        return questions.isEmpty() ? null : questions.get(0);
    }

    /**
     * Recupera N domande random per categoria
     */
    public List<tintmeQuestion> getRandomQuestions(QuestionCategory category, int count) {
        return questionRepository.findRandomByCategory(category.name(), count);
    }

    /**
     * Recupera una domanda random per materia specifica
     */
    public tintmeQuestion getRandomQuestionBySubject(String subject) {
        List<tintmeQuestion> questions = questionRepository.findRandomBySubject(subject, 1);
        return questions.isEmpty() ? null : questions.get(0);
    }

    /**
     * Valida la risposta e assegna XP se corretta
     * Aggiorna anche il punteggio quiz (1 punto per risposta corretta)
     * @return Map con: "correct" (boolean), "correctAnswer" (int), "xpEarned" (int), "message" (String), "points" (int), "rank" (int)
     */
    @Transactional
    public Map<String, Object> validateAnswer(Long questionId, Integer userAnswer, String username) {
        Map<String, Object> result = new HashMap<>();
        
        tintmeQuestion question = questionRepository.findById(questionId).orElse(null);
        if (question == null) {
            result.put("error", "Domanda non trovata");
            return result;
        }

        tintmeUserApp user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            result.put("error", "Utente non trovato");
            return result;
        }

        // Trova o crea il punteggio quiz dell'utente
        tintmeQuizScore quizScore = quizScoreRepository.findByUser(user)
            .orElseGet(() -> {
                tintmeQuizScore newScore = new tintmeQuizScore(user);
                return quizScoreRepository.save(newScore);
            });

        boolean isCorrect = question.getCorrectAnswer().equals(userAnswer);
        result.put("correct", isCorrect);
        result.put("correctAnswer", question.getCorrectAnswer());

        // Aggiorna punteggio quiz
        int xpEarned = isCorrect ? question.getXpReward() : 0;
        quizScore.recordAnswer(isCorrect, xpEarned);
        quizScoreRepository.save(quizScore);

        if (isCorrect) {
            experienceService.addExperience(user, xpEarned);
            
            result.put("xpEarned", xpEarned);
            result.put("message", "Risposta corretta! +1 punto, +" + xpEarned + " XP 🎉");
            result.put("newLevel", user.getLevel());
            result.put("totalXp", user.getExperiencePoints());
        } else {
            result.put("xpEarned", 0);
            result.put("message", "Risposta sbagliata. Riprova! 💪");
        }

        // Aggiungi statistiche quiz
        result.put("quizPoints", quizScore.getCorrectAnswers());
        result.put("quizAttempts", quizScore.getTotalAttempts());
        result.put("quizSuccessRate", String.format("%.1f%%", quizScore.getSuccessRate()));
        result.put("quizRank", getUserQuizRank(user));

        return result;
    }

    /**
     * Ottiene la posizione dell'utente nella classifica quiz
     */
    public int getUserQuizRank(tintmeUserApp user) {
        List<tintmeQuizScore> allScores = quizScoreRepository.findTopScores();
        for (int i = 0; i < allScores.size(); i++) {
            if (allScores.get(i).getUser().getId().equals(user.getId())) {
                return i + 1; // Posizione 1-based
            }
        }
        return allScores.size() + 1;
    }

    /**
     * Ottiene la classifica quiz (top N utenti)
     */
    public List<Map<String, Object>> getQuizLeaderboard(int limit) {
        List<tintmeQuizScore> topScores = quizScoreRepository.findTopScores();
        
        return topScores.stream()
            .limit(limit)
            .map(score -> {
                Map<String, Object> entry = new HashMap<>();
                entry.put("username", score.getUser().getUsername());
                entry.put("points", score.getCorrectAnswers());
                entry.put("attempts", score.getTotalAttempts());
                entry.put("successRate", String.format("%.1f%%", score.getSuccessRate()));
                entry.put("xpEarned", score.getTotalXpEarned());
                entry.put("level", score.getUser().getLevel());
                return entry;
            })
            .collect(Collectors.toList());
    }

    /**
     * Ottiene tutte le domande per categoria
     */
    public List<tintmeQuestion> getQuestionsByCategory(QuestionCategory category) {
        return questionRepository.findByCategory(category);
    }

    /**
     * Ottiene tutte le domande per materia
     */
    public List<tintmeQuestion> getQuestionsBySubject(String subject) {
        return questionRepository.findBySubject(subject);
    }

    /**
     * Salva una nuova domanda
     */
    public tintmeQuestion saveQuestion(tintmeQuestion question) {
        return questionRepository.save(question);
    }

    /**
     * Ottiene statistiche sulle domande disponibili
     */
    public Map<String, Object> getQuizStats() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalQuestions = questionRepository.count();
        long scolasticQuestions = questionRepository.findByCategory(QuestionCategory.SCOLASTICA).size();
        long socialeQuestions = questionRepository.findByCategory(QuestionCategory.SOCIALE).size();
        
        stats.put("total", totalQuestions);
        stats.put("scolastiche", scolasticQuestions);
        stats.put("sociali", socialeQuestions);
        
        return stats;
    }
}
