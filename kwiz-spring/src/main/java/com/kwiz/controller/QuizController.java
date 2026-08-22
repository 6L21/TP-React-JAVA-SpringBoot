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
import java.util.Collections;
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

  @GetMapping
  public ResponseEntity<List<Question>> getAllQuestions(@RequestParam(required = false) String category) {
    // TODO (Level 2): Supporter le paramètre optionnel `category` via `@RequestParam`
    // et appeler `quizService.getQuestionsByCategory(category)` pour retourner
    // les questions filtrées. Pour garder une implémentation sûre et compilable,
    // retourner pour l'instant toutes les questions.
    return ResponseEntity.ok(quizService.getAllQuestions());
  }

  @GetMapping("/categories")
  public ResponseEntity<List<String>> getCategories() {
    // TODO (Level 2): Exposer `GET /api/questions/categories` et retourner la
    // liste distincte des catégories en appelant `quizService.getCategories()`.
    // Pour l'instant retourner une liste vide comme valeur sûre.
    return ResponseEntity.ok(Collections.emptyList());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
    Question question = quizService.getQuestionById(id);
    return ResponseEntity.ok(question);
  }

  @PostMapping
  public ResponseEntity<Question> createQuestion(@Valid @RequestBody Question question) {
    Question createdQuestion = quizService.createQuestion(question);
    return ResponseEntity.status(HttpStatus.CREATED).body(createdQuestion);
  }

  @GetMapping("/search")
  public ResponseEntity<List<Question>> search(@RequestParam String keyword) {
    return ResponseEntity.ok(quizService.searchByKeyword(keyword));
  }

  @GetMapping("/{id}/validate/{answer}")
  public ResponseEntity<Map<String, Boolean>> validateAnswer(
      @PathVariable Long id,
      @PathVariable String answer) {
    log.info("Validate answer for question {} : answer='{}'", id, answer);
    Boolean isCorrect = quizService.isCorrectAnswer(id, answer);
    log.info("Question {} → correct={}", id, isCorrect);
    return ResponseEntity.ok(Map.of("correct", isCorrect));
  }
}
