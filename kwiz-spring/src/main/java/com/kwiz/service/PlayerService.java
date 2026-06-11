package com.kwiz.service;

import com.kwiz.exception.ResourceNotFoundException;
import com.kwiz.model.Player;
import com.kwiz.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * TODO 1.3: Service pour la logique des joueurs
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    /**
     * TODO 1.3: Créer un nouveau joueur
     */
    @Transactional
    public Player createPlayer(String name, String sessionId) {
        log.info("Creating new player: {} with sessionId: {}", name, sessionId);
        
        Player player = new Player();
        player.setName(name);
        player.setSessionId(sessionId);
        player.setIsConnected(true);
        
        return playerRepository.save(player);
    }

    /**
     * TODO 1.3: Récupérer un joueur par sessionId
     */
    @Transactional(readOnly = true)
    public Player getPlayerBySessionId(String sessionId) {
        return playerRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Player not found with sessionId: " + sessionId));
    }

    /**
     * TODO 1.3: Récupérer tous les joueurs actuellement connectés
     */
    @Transactional(readOnly = true)
    public List<Player> getConnectedPlayers() {
        return playerRepository.findByIsConnectedTrue();
    }

    /**
     * TODO 3.3: Compter les joueurs connectés
     */
    @Transactional(readOnly = true)
    public Long getConnectedPlayersCount() {
        return playerRepository.countByIsConnectedTrue();
    }

    /**
     * TODO 1.3: Marquer un joueur comme déconnecté
     */
    @Transactional
    public void disconnectPlayer(String sessionId) {
        log.info("Disconnecting player with sessionId: {}", sessionId);
        Player player = getPlayerBySessionId(sessionId);
        player.setIsConnected(false);
        playerRepository.save(player);
    }

    /**
     * TODO 3.3: Mettre à jour le nom d'un joueur
     */
    @Transactional
    public Player updatePlayerName(String sessionId, String newName) {
        Player player = getPlayerBySessionId(sessionId);
        log.info("Updating player {} name to: {}", sessionId, newName);
        player.setName(newName);
        return playerRepository.save(player);
    }
}
