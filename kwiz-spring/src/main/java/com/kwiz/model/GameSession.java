package com.kwiz.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * TODO 2.3: Entité pour tracker les sessions de jeu
 * 
 * Concepts:
 * - @Enumerated: Pour currentStatus (WAITING, IN_PROGRESS, FINISHED)
 * - @ManyToMany: Les joueurs qui participent à cette partie
 * - currentQuestionIndex: Quelle question on affiche
 */
@Entity
@Table(name = "game_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GameStatus status = GameStatus.WAITING;

    @Column(nullable = false)
    private Integer currentQuestionIndex = 0;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = true)
    private LocalDateTime endedAt;

    // TODO 2.3: Ajouter @ManyToMany pour les joueurs participants
    // Les joueurs dans cette session

    public enum GameStatus {
        WAITING, IN_PROGRESS, FINISHED
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
