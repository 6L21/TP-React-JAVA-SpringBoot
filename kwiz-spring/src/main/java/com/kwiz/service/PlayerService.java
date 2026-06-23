package com.kwiz.service;

import com.kwiz.model.Player;
import com.kwiz.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service pour la gestion des joueurs et de leurs scores.
 */
@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    // TODO: FEAT-SCORE-5 - Implémenter la création ou récupération d'un joueur
    // Consigne: 
    // 1. Vérifier si un joueur avec ce nom existe déjà via playerRepository.findByName(name)
    // 2. Si il existe, le retourner
    // 3. Sinon, créer un nouveau joueur avec ce nom et un score à 0, puis le sauvegarder
    // Indice: Utiliser .orElseGet() pour gérer le cas où le joueur n'existe pas
    @Transactional
    public Player createOrGetPlayer(String name) {
        // TODO: Implémenter la logique ici
        return null;
    }

    // TODO: FEAT-SCORE-5 - Implémenter la mise à jour du score d'un joueur
    // Consigne:
    // 1. Trouver le joueur par son nom (utiliser createOrGetPlayer ou findByName)
    // 2. Mettre à jour son score avec le nouveau score
    // 3. Sauvegarder et retourner le joueur mis à jour
    // Indice: Utiliser @Transactional pour que la mise à jour soit atomique
    @Transactional
    public Player updatePlayerScore(String name, int score) {
        // TODO: Implémenter la logique ici
        return null;
    }
}
