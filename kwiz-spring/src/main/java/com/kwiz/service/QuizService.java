package com.kwiz.service;

import com.kwiz.exception.ResourceNotFoundException;
import com.kwiz.model.Question;
import com.kwiz.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
    // TODO 2.1 — Récupérer toutes les questions depuis la base, triées par
    // orderIndex
    //
    // Indice : questionRepository expose une méthode nommée
    // findAllByOrderByOrderIndexAsc()
    // Spring Data dérive automatiquement la requête SQL à partir du nom de la
    // méthode.
    //
    // Retourner : la List<Question> retournée par le repository
    return questionRepository.findAllByOrderByOrderIndexAsc();
  }

  @Transactional(readOnly = true)
  public Question getQuestionById(Long id) {
    // TODO 2.2 — Récupérer une question par son identifiant
    //
    // Indice : questionRepository.findById(id) retourne un Optional<Question>
    // Utiliser .orElseThrow() pour lancer une ResourceNotFoundException
    // si aucune question n'est trouvée.
    // Message : "Question not found with id: " + id
    //
    // Retourner : la Question trouvée
    return questionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(
        "Question not found with id: " + id));
  }

  public List<Question> searchByKeyword(String keyword) {
    return questionRepository.searchByKeyword(keyword);
  }

  @Transactional(readOnly = true)

  public boolean isValidAnswer(Long questionId, String answer) {
    // TODO 2.3 — Vérifier que la réponse appartient aux options de la question
    //
    // Étapes :
    // 1. Récupérer la question via getQuestionById(questionId)
    // 2. Si answer == null ou question.getOptions() == null → retourner false
    // 3. Retourner true si question.getOptions().contains(answer)
    Question question = getQuestionById(questionId);
    if (answer == null || question.getOptions() == null) {
      return false;
    }
    return question.getOptions().contains(answer);
  }

  @Transactional(readOnly = true)
  public boolean isCorrectAnswer(Long questionId, String answer) {
    // TODO 2.4 — Vérifier que la réponse est la bonne réponse
    //
    // Étapes :
    // 1. Récupérer la question via getQuestionById(questionId)
    // 2. Comparer question.getCorrectAnswer() avec answer (utiliser .equals())
    //
    // Retourner : true si la réponse est correcte, false sinon
    Question question = getQuestionById(questionId);
    if (answer == null || question.getCorrectAnswer() == null) {
      return false;
    }
    return question.getCorrectAnswer().equals(answer);
  }

  @Transactional
  public Question createQuestion(Question question) {
    // TODO 2.5 — Persister une nouvelle question en base
    //
    // Indice : questionRepository.save(question) enregistre l'entité et retourne
    // l'objet sauvegardé (avec son ID généré par la BDD).
    //
    // Retourner : la Question persistée
    return questionRepository.save(question);
  }
}
