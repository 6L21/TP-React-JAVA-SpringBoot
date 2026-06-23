package com.kwiz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA pour les joueurs (version monojoueur).
 */
@Entity
@Table(name = "players")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Player name is required")
    @Column(nullable = false)
    private String name;

    // TODO: FEAT-SCORE-3 - Ajouter un champ 'score' pour stocker le score du joueur
    // Consigne: Utiliser @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    // Exemple: private Integer score = 0;
}
