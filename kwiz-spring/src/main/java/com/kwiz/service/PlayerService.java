package com.kwiz.service;

import com.kwiz.model.Player;
import com.kwiz.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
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

    public PlayerService(PlayerRepository playerRepository, PlatformTransactionManager transactionManager) {
        this.playerRepository = playerRepository;
        this.transactionTemplate = new TransactionTemplate(transactionManager);
    }

    // Créer ou récupérer un joueur existant
    @Transactional
    public Player createOrGetPlayer(String name) {
        return playerRepository.findByName(name).orElseGet(() -> playerRepository.save(new Player(null, name, 0)));
    }

    // Mise à jour du score : utilise updateScoreByName (UPDATE atomique) avec retry
    public Player updatePlayerScore(String name, int score) {
        final int maxAttempts = 3;
        DataAccessException lastError = null;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                return transactionTemplate.execute(status -> {
                    int updated = playerRepository.updateScoreByName(name, score);
                    if (updated == 0) {
                        // Le joueur n'existe pas encore : on le crée directement avec ce score.
                        return playerRepository.save(new Player(null, name, score));
                    }
                    return playerRepository.findByName(name)
                            .orElseThrow(() -> new IllegalStateException("Joueur introuvable après mise à jour: " + name));
                });
            } catch (DataAccessException ex) {
                lastError = ex;
            }
        }

        throw lastError;
    }

    // Retourne le leaderboard (top N) sous forme (name, score)
    public List<LeaderboardEntry> getLeaderboard(int size) {
        // TODO (Level 1): Implémenter la récupération du top N joueurs.
        // Que faire :
        // 1) Normaliser la taille : si `size <= 0` alors `size = 10`.
        // 2) Construire un `Pageable` : `Pageable p = PageRequest.of(0, size);`.
        // 3) Appeler le repository : `List<Player> top = playerRepository.findAllByOrderByScoreDesc(p);`
        // 4) Mapper chaque `Player` vers `LeaderboardEntry` :
        //      return top.stream()
        //                 .map(p -> new LeaderboardEntry(p.getName(), p.getScore()))
        //                 .collect(Collectors.toList());
        // Remarque : conservez la `PageRequest` pour limiter le nombre de résultats côté DB.
        // Extrait d'exemple (pseudo-code) :
        // if (size <= 0) size = 10;
        // Pageable p = PageRequest.of(0, size);
        // return playerRepository.findAllByOrderByScoreDesc(p).stream()
        //     .map(ply -> new LeaderboardEntry(ply.getName(), ply.getScore()))
        //     .collect(Collectors.toList());

        // PLACEHOLDER: retourne une liste vide pour que le projet reste compilable.
        return java.util.Collections.emptyList();
    }
}

