package com.kwiz.repository;

import com.kwiz.model.Answer;
import com.kwiz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * TODO 1.4: Repository pour les Answers
 */
@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    // TODO 1.4: Récupérer toutes les réponses pour une question
    List<Answer> findByQuestion(Question question);

    // TODO 3.1: Vérifier si un joueur a déjà répondu à une question
    Optional<Answer> findByPlayerIdAndQuestionId(Long playerId, Long questionId);

    // TODO 4.1: Compter les réponses correctes d'un joueur
    Long countByPlayerIdAndIsCorrectTrue(Long playerId);
}
