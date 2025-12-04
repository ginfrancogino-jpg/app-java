package com.tintme.service;

import com.tintme.model.tintmeKindnessChallenge;
import com.tintme.repository.tintmeKindnessChallengeRepositoryApp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@Transactional
public class tintmeChallengeService {

    @Autowired
    private tintmeKindnessChallengeRepositoryApp challengeRepository;

    private static final List<String> EASY_CHALLENGES = Arrays.asList(
            "Sorridi a uno sconosciuto oggi",
            "Complimenta qualcuno sinceramente",
            "Ringrazia qualcuno che ti ha aiutato",
            "Condividi qualcosa che ti piace sui social",
            "Scrivi un messaggio gentile a un amico"
    );

    private static final List<String> MEDIUM_CHALLENGES = Arrays.asList(
            "Offri il tuo aiuto a qualcuno senza che te lo chieda",
            "Fai un piccolo regalo inaspettato",
            "Dedica del tempo ad ascoltare qualcuno",
            "Fai volontariato per un'ora",
            "Sostieni una causa che ti sta a cuore"
    );

    private static final List<String> HARD_CHALLENGES = Arrays.asList(
            "Organizza un evento per la tua comunità",
            "Perdona qualcuno che ti ha ferito",
            "Condividi una tua vulnerabilità con qualcuno",
            "Fai qualcosa di gentile per qualcuno che non ti piace",
            "Dedica una giornata intera ad aiutare gli altri"
    );

    public tintmeKindnessChallenge getDailyChallenge() {
        LocalDate today = LocalDate.now();
        
        return challengeRepository.findByDate(today)
                .orElseGet(() -> createDailyChallenge(today));
    }

    private tintmeKindnessChallenge createDailyChallenge(LocalDate date) {
        Random random = new Random();
        tintmeKindnessChallenge.Difficulty difficulty;
        String description;
        int xpReward;

        int difficultyRoll = random.nextInt(10);
        if (difficultyRoll < 5) { // 50% facile
            difficulty = tintmeKindnessChallenge.Difficulty.FACILE;
            description = EASY_CHALLENGES.get(random.nextInt(EASY_CHALLENGES.size()));
            xpReward = 10;
        } else if (difficultyRoll < 8) { // 30% media
            difficulty = tintmeKindnessChallenge.Difficulty.MEDIA;
            description = MEDIUM_CHALLENGES.get(random.nextInt(MEDIUM_CHALLENGES.size()));
            xpReward = 20;
        } else { // 20% difficile
            difficulty = tintmeKindnessChallenge.Difficulty.DIFFICILE;
            description = HARD_CHALLENGES.get(random.nextInt(HARD_CHALLENGES.size()));
            xpReward = 30;
        }

        tintmeKindnessChallenge challenge = new tintmeKindnessChallenge();
        challenge.setDate(date);
        challenge.setDifficulty(difficulty);
        challenge.setChallenge(description);
        challenge.setXpReward(xpReward);

        return challengeRepository.save(challenge);
    }

    public List<tintmeKindnessChallenge> getAllChallenges() {
        return challengeRepository.findByOrderByDateDesc();
    }

    public Optional<tintmeKindnessChallenge> getChallengeById(Long id) {
        return challengeRepository.findById(id);
    }
}
