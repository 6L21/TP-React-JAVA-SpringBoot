package com.kwiz.controller;

import com.kwiz.model.Player;
import com.kwiz.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller pour la gestion des joueurs et de leurs scores.
 */
@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    // TODO: FEAT-SCORE-6 - Créer un endpoint pour créer ou récupérer un joueur
    // Consigne:
    // - Méthode: POST
    // - Paramètre: @RequestParam String name
    // - Retour: ResponseEntity<Player> avec le joueur créé ou existant
    // Indice: Utiliser playerService.createOrGetPlayer(name)
    @PostMapping
    public ResponseEntity<Player> createOrGetPlayer(@RequestParam String name) {
        // TODO: Implémenter l'endpoint ici
        return null;
    }

    // TODO: FEAT-SCORE-6 - Créer un endpoint pour mettre à jour le score d'un joueur
    // Consigne:
    // - Méthode: PUT
    // - Chemin: /{name}/score
    // - Paramètres: @PathVariable String name, @RequestParam int score
    // - Retour: ResponseEntity<Player> avec le joueur mis à jour
    // Indice: Utiliser playerService.updatePlayerScore(name, score)
    @PutMapping("/{name}/score")
    public ResponseEntity<Player> updateScore(
            @PathVariable String name,
            @RequestParam int score) {
        // TODO: Implémenter l'endpoint ici
        return null;
    }
}
