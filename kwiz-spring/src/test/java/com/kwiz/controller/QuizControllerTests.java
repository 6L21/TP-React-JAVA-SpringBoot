package com.kwiz.controller;

import com.kwiz.model.Question;
import com.kwiz.service.QuizService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * TODO 7.2 — Tests d'intégration de la couche Controller avec @WebMvcTest.
 *
 * Concepts clés :
 * - @WebMvcTest     : charge uniquement la couche Web (controllers + filtres HTTP)
 *                     Beaucoup plus rapide que @SpringBootTest (pas de BDD, pas de contexte complet)
 * - @MockBean       : remplace QuizService par un mock Mockito dans le contexte Spring
 * - MockMvc         : simule des appels HTTP sans démarrer de vrai serveur
 * - jsonPath("$[0].question") : valide le corps JSON avec une expression JsonPath
 *   → "$" = racine, "[0]" = premier élément du tableau, ".question" = champ
 * - excludeAutoConfiguration : désactive la sécurité auto pour tester uniquement la logique HTTP
 */
@WebMvcTest(
    value = QuizController.class,
    excludeAutoConfiguration = {SecurityAutoConfiguration.class}
)
@DisplayName("QuizController — Tests d'intégration (WebMvcTest)")
public class QuizControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private QuizService quizService;

    /**
     * TODO 7.2a — Tester GET /api/questions → 200 avec la liste
     *
     * Étapes :
     * 1. Créer une Question mock : new Question(1L, "Capitale ?", List.of("Paris","Lyon","Marseille"), "Paris", 1)
     * 2. when(quizService.getAllQuestions()).thenReturn(List.of(q))
     * 3. mockMvc.perform(get("/api/questions"))
     *           .andExpect(status().isOk())
     *           .andExpect(jsonPath("$[0].question").value("Capitale ?"))
     */
    @Test
    @DisplayName("GET /api/questions → 200 avec la liste des questions")
    void testGetAllQuestions_Returns200() throws Exception {
        Question q = new Question(1L, "Capitale ?", List.of("Paris", "Lyon", "Marseille"), "Paris", 1);
        when(quizService.getAllQuestions()).thenReturn(List.of(q));
        mockMvc.perform(get("/api/questions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].question").value("Capitale ?"));
    }

    /**
     * TODO 7.2b — Tester GET /api/questions/1/validate/Paris → {correct: true}
     *
     * Étapes :
     * 1. when(quizService.isCorrectAnswer(1L, "Paris")).thenReturn(true)
     * 2. mockMvc.perform(get("/api/questions/1/validate/Paris"))
     *           .andExpect(status().isOk())
     *           .andExpect(jsonPath("$.correct").value(true))
     */
    @Test
    @DisplayName("GET /api/questions/1/validate/Paris → {correct: true}")
    void testValidateAnswer_Correct() throws Exception {
        when(quizService.isCorrectAnswer(1L, "Paris")).thenReturn(true);
        mockMvc.perform(get("/api/questions/1/validate/Paris"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));
    }

    /**
     * TODO 7.2c — Tester GET /api/questions/1/validate/Lyon → {correct: false}
     *
     * Même structure que 7.2b mais avec "Lyon" et thenReturn(false)
     */
    @Test
    @DisplayName("GET /api/questions/1/validate/Lyon → {correct: false}")
    void testValidateAnswer_Incorrect() throws Exception {
        when(quizService.isCorrectAnswer(1L, "Lyon")).thenReturn(false);
        mockMvc.perform(get("/api/questions/1/validate/Lyon"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(false));
    }
}
