package com.kwiz.model;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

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
@DynamicInsert
@DynamicUpdate  
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Player name is required")
    @Column(nullable = false,unique = true)
    private String name;

    // score du joueur (colonne ajoutée en migration FEAT-SCORE)

    @Column(nullable = false, columnDefinition = "INT DEFAULT 0")
    private Integer score = 0;
}
