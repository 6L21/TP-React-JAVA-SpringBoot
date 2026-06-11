package com.kwiz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * TODO 1.4: Entité JPA pour les réponses des joueurs
 * 
 * Concepts:
 * - @ManyToOne: Relation vers Player et Question
 * - @JoinColumn: Création des clés étrangères
 * - responseTime: Pour calculer les bonus temps (TODO 4.1)
 * - isCorrect: Flag calculé automatiquement
 */
@Entity
@Table(name = "answers", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"player_id", "question_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @NotBlank(message = "Answer is required")
    @Column(nullable = false)
    private String playerAnswer;

    @Column(nullable = false)
    private LocalDateTime answeredAt;

    // TODO 1.4: Ajouter calcul automatique de isCorrect
    @Column(nullable = false)
    private Boolean isCorrect;

    // TODO 4.1: Ajouter responseTime pour bonus temps
    @Column(nullable = true)
    private Long responseTimeMs; // Temps en millisecondes

    @PrePersist
    protected void onCreate() {
        answeredAt = LocalDateTime.now();
        // isCorrect est calculé et affecté par GameService avant la persistance
    }
}
