package com.kwiz.service;

import com.kwiz.model.Player;
import com.kwiz.repository.PlayerRepository;
import com.kwiz.repository.QuestionRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.stream.Collectors;

import com.kwiz.model.LeaderboardEntry;

/**
 * Service pour la gestion des joueurs et de leurs scores.
 */
@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final TransactionTemplate transactionTemplate;
    private final QuestionRepository questionRepository;

    public PlayerService(PlayerRepository playerRepository, PlatformTransactionManager transactionManager, QuestionRepository questionRepository) {
        this.playerRepository = playerRepository;
        this.transactionTemplate = new TransactionTemplate(transactionManager);
        this.questionRepository = questionRepository;
    }

    // Créer ou récupérer un joueur existant
    @Transactional
    public Player createOrGetPlayer(String name) {
        return playerRepository.findByName(name).orElseGet(() -> playerRepository.save(new Player(null, name, 0)));
    }

    // Mise à jour du score : utilise updateScoreByName (UPDATE atomique) avec retry
    @Transactional
    public Player updatePlayerScore(String name, int score) {
        final int maxAttempts = 3;
        DataAccessException lastError = null;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                return transactionTemplate.execute(status -> {
                    long maxQuestions = questionRepository.count();
                    int safeScore = Math.max(0, Math.min(score, (int) maxQuestions));
                    int updated = playerRepository.updateScoreByName(name, safeScore);
                    if (updated == 0) {
                        // Le joueur n'existe pas encore : on le crée directement avec ce score.
                        return playerRepository.save(new Player(null, name, safeScore));
                    }
                    return playerRepository.findByName(name)
                            .orElseThrow(
                                    () -> new IllegalStateException("Joueur introuvable après mise à jour: " + name));
                });
            } catch (DataAccessException ex) {
                lastError = ex;
            }
        }

        throw lastError;
    }

    // Retourne le leaderboard (top N) sous forme (name, score)
    public List<LeaderboardEntry> getLeaderboard(int size) {

        if (size <= 0) {
            size = 10;
        }

        Pageable pageable = PageRequest.of(0, size);
        List<Player> top = playerRepository.findTopOrdered(pageable);
        return top.stream()
                .map(p -> new LeaderboardEntry(p.getName(), p.getScore() == null ? 0 : p.getScore()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Player findByName(String name) {
        return playerRepository.findByName(name)
                .orElseThrow(() -> new java.util.NoSuchElementException("Player not found: " + name));
    }
}
