package com.kwiz.repository;

import com.kwiz.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * TODO 1.3: Repository pour les Players
 */
@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {

    // TODO 1.3: Trouver un joueur par sessionId (socket.io ID)
    Optional<Player> findBySessionId(String sessionId);

    // TODO 3.3: Trouver tous les joueurs connectés
    List<Player> findByIsConnectedTrue();

    // TODO 2.3: Trouver le nombre de joueurs connectés
    Long countByIsConnectedTrue();
}
