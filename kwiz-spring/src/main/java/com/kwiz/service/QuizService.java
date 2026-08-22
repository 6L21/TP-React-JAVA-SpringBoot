package com.kwiz.service;

import com.kwiz.exception.ResourceNotFoundException;
import com.kwiz.model.Question;
import com.kwiz.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Collections;

/**
 * Service pour la logique métier des questions.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class QuizService {

  private final QuestionRepository questionRepository;

  @Transactional(readOnly = true)
  public List<Question> getAllQuestions() {
    return questionRepository.findAllByOrderByOrderIndexAsc();
  }

    @Transactional(readOnly = true)
    public List<Question> getQuestionsByCategory(String category) {
      // TODO (Level 2): Retourner les questions pour la `category` fournie.
      // Utiliser `questionRepository.findByCategoryOrderByOrderIndexAsc(category)`
      // pour filtrer et ordonner ; si `category` est null/blank, retourner toutes
      // les questions. Pour l'exercice, conserver un comportement sûr :
      // retourner toutes les questions (comportement par défaut).
      return getAllQuestions();
    }

    @Transactional(readOnly = true)
    public List<String> getCategories() {
      // TODO (Level 2): Retourner la liste distincte des catégories.
      // Implémenter en invoquant `questionRepository.findDistinctCategories()`
      // qui doit être annotée avec `@Query` (JPQL) pour obtenir les catégories.
      // Pour l'instant, retourner une liste vide comme valeur sûre.
      return Collections.emptyList();
    }

  @Transactional(readOnly = true)
  public Question getQuestionById(Long id) {
    return questionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
        "Question not found with id: " + id));
  }

  public List<Question> searchByKeyword(String keyword) {
    return questionRepository.searchByKeyword(keyword);
  }

  @Transactional(readOnly = true)
  public boolean isValidAnswer(Long questionId, String answer) {
    Question question = getQuestionById(questionId);
    if (answer == null || question.getOptions() == null) {
      return false;
    }
    return question.getOptions().contains(answer);
  }

  @Transactional(readOnly = true)
  public boolean isCorrectAnswer(Long questionId, String answer) {
    Question question = getQuestionById(questionId);
    if (answer == null || question.getCorrectAnswer() == null) {
      return false;
    }
    return question.getCorrectAnswer().equals(answer);
  }

  @Transactional
  public Question createQuestion(Question question) {
    return questionRepository.save(question);
  }
}
