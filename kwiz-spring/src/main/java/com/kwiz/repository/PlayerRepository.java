package com.kwiz.repository;

import com.kwiz.model.Player;

import java.lang.reflect.Array;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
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
    // NOTE: Cette méthode faisait partie de la fonctionnalité "Leaderboard global".
    // TODO (Level 1): Implémenter la requête Spring Data / JPQL qui retourne les joueurs
    // triés par `score` décroissant et supporte la pagination via un `Pageable`.
    // Exemple (pseudo-code) :
    //   // signature de repository Spring Data
    //   List<Player> findAllByOrderByScoreDesc(Pageable pageable);
    // Spring Data génère automatiquement l'implémentation à partir du nom de la méthode.
    // Si vous préférez une requête explicite, utilisez :
    //   @Query("SELECT p FROM Player p ORDER BY p.score DESC")
    //   List<Player> findTopOrdered(Pageable pageable);
    // PLACEHOLDER: on fournit une implémentation par défaut qui retourne une liste vide
    // pour que le projet reste compilable pendant l'exercice pédagogique.
    default java.util.List<com.kwiz.model.Player> findAllByOrderByScoreDesc(org.springframework.data.domain.Pageable pageable) {
        return java.util.Collections.emptyList();
    }

}
