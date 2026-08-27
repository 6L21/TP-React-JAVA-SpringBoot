package com.kwiz.repository;

import com.kwiz.model.Answer;
import com.kwiz.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour les Answers (version monojoueur).
 */
@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findByQuestion(Question question);

    // Use the player relationship's name property (Answer has a Player field)
    @Query("SELECT a FROM Answer a WHERE a.player.name = :name ORDER BY a.answeredAt DESC")
    List<Answer> findPlayerAnswersOrderByAnsweredAtDesc(@Param("name") String name);
}
