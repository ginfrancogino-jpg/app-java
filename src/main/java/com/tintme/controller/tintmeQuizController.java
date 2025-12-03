package com.tintme.controller;

import com.tintme.model.tintmeQuestion;
import com.tintme.model.tintmeQuestion.QuestionCategory;
import com.tintme.service.tintmeQuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controller per gestire quiz a risposta multipla
 * Supporta domande scolastiche e sociali con sistema XP integrato
 */
@Controller
@RequestMapping("/quiz")
public class tintmeQuizController {

    @Autowired
    private tintmeQuizService quizService;

    /**
     * GET /quiz/random?category=SCOLASTICA
     * Recupera una domanda random per categoria
     */
    @GetMapping("/random")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getRandomQuestion(@RequestParam String category) {
        try {
            QuestionCategory cat = QuestionCategory.valueOf(category.toUpperCase());
            tintmeQuestion question = quizService.getRandomQuestion(cat);
            
            if (question == null) {
                return ResponseEntity.notFound().build();
            }

            Map<String, Object> response = new HashMap<>();
            response.put("id", question.getId());
            response.put("question", question.getQuestion());
            response.put("option1", question.getOption1());
            response.put("option2", question.getOption2());
            response.put("option3", question.getOption3());
            response.put("option4", question.getOption4());
            response.put("category", question.getCategory());
            response.put("subject", question.getSubject());
            response.put("xpReward", question.getXpReward());
            response.put("difficulty", question.getDifficulty());
            // NON inviare correctAnswer al client!

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Categoria non valida"));
        }
    }

    /**
     * GET /quiz/random-by-subject?subject=Matematica
     * Recupera una domanda random per materia specifica
     */
    @GetMapping("/random-by-subject")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getRandomQuestionBySubject(@RequestParam String subject) {
        tintmeQuestion question = quizService.getRandomQuestionBySubject(subject);
        
        if (question == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", question.getId());
        response.put("question", question.getQuestion());
        response.put("option1", question.getOption1());
        response.put("option2", question.getOption2());
        response.put("option3", question.getOption3());
        response.put("option4", question.getOption4());
        response.put("category", question.getCategory());
        response.put("subject", question.getSubject());
        response.put("xpReward", question.getXpReward());
        response.put("difficulty", question.getDifficulty());

        return ResponseEntity.ok(response);
    }

    /**
     * POST /quiz/answer
     * Body: {"questionId": 1, "userAnswer": 2, "username": "gabriele"}
     * Valida risposta e assegna XP se corretta
     */
    @PostMapping("/answer")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> submitAnswer(@RequestBody Map<String, Object> payload) {
        try {
            Long questionId = Long.valueOf(payload.get("questionId").toString());
            Integer userAnswer = Integer.valueOf(payload.get("userAnswer").toString());
            String username = payload.get("username").toString();

            Map<String, Object> result = quizService.validateAnswer(questionId, userAnswer, username);
            
            if (result.containsKey("error")) {
                return ResponseEntity.badRequest().body(result);
            }

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Dati non validi: " + e.getMessage()));
        }
    }

    /**
     * GET /quiz/stats
     * Statistiche sulle domande disponibili
     */
    @GetMapping("/stats")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getQuizStats() {
        return ResponseEntity.ok(quizService.getQuizStats());
    }

    /**
     * GET /quiz/leaderboard?limit=10
     * Classifica quiz (top utenti per punti)
     */
    @GetMapping("/leaderboard")
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> getQuizLeaderboard(
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(quizService.getQuizLeaderboard(limit));
    }

    /**
     * GET /quiz/multiple?category=SCOLASTICA&count=5
     * Recupera N domande random per categoria
     */
    @GetMapping("/multiple")
    @ResponseBody
    public ResponseEntity<?> getMultipleQuestions(
            @RequestParam String category,
            @RequestParam(defaultValue = "5") int count) {
        try {
            QuestionCategory cat = QuestionCategory.valueOf(category.toUpperCase());
            List<tintmeQuestion> questions = quizService.getRandomQuestions(cat, count);
            
            // Rimuovi correctAnswer da tutte le domande
            List<Map<String, Object>> response = questions.stream().map(q -> {
                Map<String, Object> qMap = new HashMap<>();
                qMap.put("id", q.getId());
                qMap.put("question", q.getQuestion());
                qMap.put("option1", q.getOption1());
                qMap.put("option2", q.getOption2());
                qMap.put("option3", q.getOption3());
                qMap.put("option4", q.getOption4());
                qMap.put("category", q.getCategory());
                qMap.put("subject", q.getSubject());
                qMap.put("xpReward", q.getXpReward());
                qMap.put("difficulty", q.getDifficulty());
                return qMap;
            }).toList();

            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Categoria non valida"));
        }
    }
}
