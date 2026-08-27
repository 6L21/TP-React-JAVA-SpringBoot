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
    return ResponseEntity.ok(quizService.getQuestionsByCategory(category));
  }

  @GetMapping("/categories")
  public ResponseEntity<List<String>> getCategories() {
    return ResponseEntity.ok(quizService.getCategories());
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
