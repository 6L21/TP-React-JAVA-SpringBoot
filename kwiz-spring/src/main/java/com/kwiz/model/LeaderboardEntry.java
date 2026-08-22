package com.kwiz.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO simple pour exposer le classement (pseudo + score).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardEntry {
    // DTO minimal exposant le pseudo et le score.
    // TODO (Level 1): Ce DTO doit rester simple (champs `name`, `score`).
    // Indications d'implémentation :
    // - Gardez les annotations Lombok (`@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`).
    // - Utilisez ce DTO dans le service pour mapper `Player -> LeaderboardEntry`.
    // Exemple (pseudo-code) dans le service :
    //   new LeaderboardEntry(player.getName(), player.getScore())
    private String name;
    private Integer score;
}
