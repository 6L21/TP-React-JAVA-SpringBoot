package com.kwiz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * TODO 1.3: Entité JPA pour les joueurs
 * 
 * Concepts:
 * - Relation @OneToMany vers Answer
 * - Timestamps: createdAt, lastActivityAt
 * - isConnected: Pour tracker qui est actif en temps réel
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
    @Column(nullable = false, unique = false)
    private String name;

    // TODO 1.3: Ajouter sessionId (socket.io ID)
    private String sessionId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime lastActivityAt;

    // TODO 1.3: Ajouter colonne 'isConnected' 
    @Column(nullable = false)
    private Boolean isConnected = true;

    // Relation: Un joueur peut donner plusieurs réponses
    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Answer> answers;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        lastActivityAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        lastActivityAt = LocalDateTime.now();
    }
}
