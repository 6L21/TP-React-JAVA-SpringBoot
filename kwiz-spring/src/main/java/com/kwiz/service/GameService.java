package com.kwiz.service;

import com.kwiz.exception.CheatingAttemptException;
import com.kwiz.model.Answer;
import com.kwiz.model.Player;
import com.kwiz.model.Question;
import com.kwiz.repository.AnswerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * TODO 2.2: Service pour la logique du jeu
 * 
 * Cela gère:
 * - Validation des réponses
 * - Calcul des stats en temps réel
 * - Détection de triche
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class GameService {

    private final AnswerRepository answerRepository;
    private final QuizService quizService;
    private final PlayerService playerService;

    /**
     * TODO 2.2: Soumettre une réponse à une question
     * 
     * IMPORTANT: C'est ici qu'on fait toute la validation !
     * Jamais faire confiance aux données du client !
     */
    @Transactional
    public Answer submitAnswer(String playerSessionId, Long questionId, String playerAnswer) {
        
        // 1️⃣ Vérifier que le joueur existe
        Player player = playerService.getPlayerBySessionId(playerSessionId);
        log.debug("Player {} submitted answer for question {}", playerSessionId, questionId);
        
        // 2️⃣ Vérifier que la question existe
        Question question = quizService.getQuestionById(questionId);
        
        // 3️⃣ CRITIQUE: Vérifier que la réponse est valide
        if (!quizService.isValidAnswer(questionId, playerAnswer)) {
            log.warn("⚠️ CHEATING ATTEMPT: Invalid answer '{}' for question {}", 
                    playerAnswer, questionId);
            throw new CheatingAttemptException(
                    "Invalid answer provided. Not in the options list.");
        }
        
        // 4️⃣ Vérifier qu'on n'a pas déjà répondu à cette question
        if (answerRepository.findByPlayerIdAndQuestionId(player.getId(), questionId).isPresent()) {
            log.warn("⚠️ CHEATING ATTEMPT: Double answer from player {} for question {}", 
                    playerSessionId, questionId);
            throw new CheatingAttemptException(
                    "You have already answered this question!");
        }
        
        // ✅ Tout est OK, créer l'answer
        Answer answer = new Answer();
        answer.setPlayer(player);
        answer.setQuestion(question);
        answer.setPlayerAnswer(playerAnswer);
        answer.setIsCorrect(quizService.isCorrectAnswer(questionId, playerAnswer));
        
        log.info("✅ Answer accepted from player {}: {}", playerSessionId, playerAnswer);
        return answerRepository.save(answer);
    }

    /**
     * TODO 2.2: Récupérer les stats des réponses pour une question
     * Format: [voix_opt1, voix_opt2, voix_opt3]
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getQuestionStats(Long questionId) {
        Question question = quizService.getQuestionById(questionId);
        List<Answer> answers = answerRepository.findByQuestion(question);
        
        // TODO 2.2: Implémenter le compte des votes par option
        Map<String, Object> stats = new HashMap<>();
        stats.put("questionId", questionId);
        // À faire: parser les options et compter combien de votes chaque option a
        
        return stats;
    }

    /**
     * TODO 2.5: Vérifier si TOUS les joueurs ont répondu
     */
    @Transactional(readOnly = true)
    public boolean hasAllPlayersAnswered(Long questionId) {
        Long connectedPlayers = playerService.getConnectedPlayersCount();
        
        // TODO 2.5: Compter les réponses uniques pour cette question
        // et vérifier si = connectedPlayers
        
        return false; // À implémenter
    }

    /**
     * TODO 4.1: Calculer les scores finaux
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getPlayerScore(Long playerId) {
        Long correctAnswers = answerRepository.countByPlayerIdAndIsCorrectTrue(playerId);
        
        Map<String, Object> score = new HashMap<>();
        score.put("playerId", playerId);
        score.put("correctAnswers", correctAnswers);
        // TODO 4.1: Ajouter bonus temps, multiplicateur, etc.
        
        return score;
    }

    /**
     * TODO 4.2: Récupérer le leaderboard
     */
    @Transactional(readOnly = true)
    public List<Map<String, Object>> getLeaderboard() {
        List<Player> players = playerService.getConnectedPlayers();
        
        return players.stream()
                .map(player -> {
                    Map<String, Object> ranking = new HashMap<>();
                    ranking.put("playerName", player.getName());
                    ranking.put("score", getPlayerScore(player.getId()));
                    return ranking;
                })
                .collect(Collectors.toList());
    }
}
