package com.kwiz.controller;

import com.kwiz.model.Player;
import com.kwiz.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.kwiz.model.LeaderboardEntry;

/**
 * REST Controller pour la gestion des joueurs et de leurs scores.
 */
@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;
    private final com.kwiz.service.AnswerService answerService;

    // Endpoint: créer ou récupérer un joueur (POST)
    @PostMapping
    public ResponseEntity<Player> createOrGetPlayer(@RequestParam String name) {
        return ResponseEntity.ok(playerService.createOrGetPlayer(name));
    }

    // Endpoint: mettre à jour le score d'un joueur (PUT /{name}/score)
    @PutMapping("/{name}/score")
    public ResponseEntity<Player> updateScore(
            @PathVariable String name,
            @RequestParam int score) {
        return ResponseEntity.ok(playerService.updatePlayerScore(name, score));
    }

    // Endpoint: obtenir le leaderboard global (top N)
    @GetMapping("/leaderboard")
    public ResponseEntity<List<LeaderboardEntry>> getLeaderboard(@RequestParam(defaultValue = "10") int size) {
        // TODO (Level 1): Implémenter l'endpoint qui retourne le top N joueurs.
        // Étapes recommandées :
        // 1) Récupérer `size` depuis la query param (déjà fait via @RequestParam).
        // 2) Appeler `playerService.getLeaderboard(size)` pour obtenir `List<LeaderboardEntry>`.
        // 3) Retourner `ResponseEntity.ok(list)`.
        // Exemple (pseudo-code) :
        //   List<LeaderboardEntry> board = playerService.getLeaderboard(size);
        //   return ResponseEntity.ok(board);

        // PLACEHOLDER: retourne une liste vide pour que l'API compile durant l'exercice.
        return ResponseEntity.ok(java.util.Collections.emptyList());
    }

    @GetMapping("/{name}/answers")
    public ResponseEntity<java.util.List<com.kwiz.dto.AnswerSessionDto>> getAnswers(@PathVariable String name) {
        // TODO: Retourner l'historique des réponses d'un joueur, groupé par session et trié du plus récent au plus ancien.
        return ResponseEntity.ok(java.util.Collections.emptyList());
    }
}
