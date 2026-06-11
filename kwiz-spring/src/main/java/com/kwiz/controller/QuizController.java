package com.kwiz.controller;

import com.kwiz.model.Question;
import com.kwiz.service.QuizService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

/**
 * REST Controller pour les Questions du quiz.
 */
@Slf4j
@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuizController {

  private final QuizService quizService;

  /**
   * GET /api/questions — toutes les questions
   */
  @GetMapping
  public ResponseEntity<List<Question>> getAllQuestions() {
    // TODO 3.1 — Retourner la liste de toutes les questions avec un statut HTTP 200
    //
    // Étapes :
    // 1. Appeler quizService.getAllQuestions()
    // 2. Encapsuler le résultat dans ResponseEntity.ok(...)
    //
    // Indice : ResponseEntity.ok(valeur) = statut 200 + corps JSON automatique
    return ResponseEntity.ok(quizService.getAllQuestions());
  }

  /**
   * GET /api/questions/{id} — une question par ID
   */
  @GetMapping("/{id}")
  public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
    // TODO 3.2 — Retourner une question par son ID avec un statut HTTP 200
    //
    // Étapes :
    // 1. Appeler quizService.getQuestionById(id)
    // 2. Retourner 200 OK avec la question
    //
    // Note : si la question n'existe pas, QuizService lance
    // ResourceNotFoundException
    // qui est interceptée automatiquement (voir GlobalExceptionHandler)
    Question question = quizService.getQuestionById(id);
    return ResponseEntity.ok(question);
  }

  /**
   * POST /api/questions — créer une nouvelle question
   */
  @PostMapping
  public ResponseEntity<Question> createQuestion(@Valid @RequestBody Question question) {
    // TODO 6.1 — Ajouter @Valid devant @RequestBody pour activer la validation Bean
    // Validation
    // Indice : importer jakarta.validation.Valid et écrire @Valid @RequestBody
    // Question question
    // Test : POST sans champ "question" → doit retourner 400 avec le message
    // d'erreur
    // TODO 3.3 — Créer une question et retourner un statut HTTP 201
    //
    // Étapes :
    // 1. Appeler quizService.createQuestion(question)
    // 2. Retourner 201 CREATED avec la question persistée
    //
    // Indice : ResponseEntity.status(HttpStatus.CREATED).body(valeur)
    Question createdQuestion = quizService.createQuestion(question);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdQuestion);
  }

  @GetMapping("/search")
  public ResponseEntity<List<Question>> search(@RequestParam String keyword) {
    return ResponseEntity.ok(quizService.searchByKeyword(keyword));
  }

  /**
   * GET /api/questions/{id}/validate/{answer} — vérifier si la réponse est
   * correcte
   */
  @GetMapping("/{id}/validate/{answer}")
  public ResponseEntity<Map<String, Boolean>> validateAnswer(
      @PathVariable Long id,
      @PathVariable String answer) {
    // TODO 3.4 — Valider la réponse et retourner un objet JSON {"correct":
    // true/false}
    //
    // Étapes :
    // 1. Appeler quizService.isCorrectAnswer(id, answer)
    // 2. Retourner 200 OK avec Map.of("correct", isCorrect)
    //
    // Résultat attendu en JSON : {"correct": true} ou {"correct": false}
    // TODO 6.5 — Logger la requête entrante et le résultat
    // Indice : log.info("Validate answer for question {} : answer='{}'", id,
    // answer)
    log.info("Validate answer for question {} : answer='{}'", id, answer);
    Boolean isCorrect = quizService.isCorrectAnswer(id, answer);
    // Indice : log.info("Question {} → correct={}", id, isCorrect)
    log.info("Question {} → correct={}", id, isCorrect);
    return ResponseEntity.ok(Map.of("correct", isCorrect));
  }
}
