package com.kwiz.repository;

import com.kwiz.model.Answer;
import com.kwiz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour les Answers (version monojoueur).
 */
@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findByQuestion(Question question);

    // TODO: Retourner les réponses d'un joueur, triées par date (du plus récent au plus ancien), groupables par session.
    default java.util.List<Answer> findByPlayerNameOrderByAnsweredAtDesc(@org.springframework.data.repository.query.Param("name") String name) {
        return java.util.Collections.emptyList();
    }
}
