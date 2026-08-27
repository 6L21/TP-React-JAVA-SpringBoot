package com.kwiz.repository;

import com.kwiz.model.Player;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository pour les Players (version monojoueur).
 */
@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    // Aucune méthode personnalisée nécessaire : les méthodes de base de
    // JpaRepository suffisent.

    // Méthode trouvant un joueur par nom (case-insensitive)
    @Query("SELECT new com.kwiz.model.Player(p.id, p.name, p.score) FROM Player p WHERE LOWER(p.name) = LOWER(:name)")
    Optional<Player> findByName(@Param("name") String name);

    // Mise à jour atomique en une seule requête SQL : évite le cycle
    // "lire l'entité puis la ré-écrire" (merge/save) qui peut provoquer
    // une erreur "Record has changed since last read" en cas d'appels
    // concurrents (ex: double appel de useEffect en React StrictMode).
    @Modifying
    @Query("UPDATE Player p SET p.score = :score WHERE LOWER(p.name) = LOWER(:name)")
    int updateScoreByName(@Param("name") String name, @Param("score") int score);

    // Récupérer les joueurs triés par score décroissant avec pagination (top N)
    @Query("SELECT p FROM Player p ORDER BY p.score DESC")
    List<Player> findTopOrdered(Pageable pageable);

    // Retourne tous les joueurs triés par score décroissant (sans pagination)
    List<Player> findAllByOrderByScoreDesc();

}
