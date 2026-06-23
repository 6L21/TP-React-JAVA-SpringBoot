package com.kwiz.repository;

import com.kwiz.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour les Players (version monojoueur).
 */
@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    // Aucune méthode personnalisée nécessaire : les méthodes de base de JpaRepository suffisent.
}
