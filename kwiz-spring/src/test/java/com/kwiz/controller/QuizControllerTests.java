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

/** Tests d'intégration de la couche Controller avec @WebMvcTest */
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

    /** Tester GET /api/questions → 200 avec la liste */
    @Test
    @DisplayName("GET /api/questions → 200 avec la liste des questions")
    void testGetAllQuestions_Returns200() throws Exception {
        Question q = new Question(1L, "Capitale ?", List.of("Paris", "Lyon", "Marseille"), "Paris", "Géographie", 1);
        when(quizService.getAllQuestions()).thenReturn(List.of(q));
        mockMvc.perform(get("/api/questions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].question").value("Capitale ?"));
    }

    /** Tester GET /api/questions/1/validate/Paris → {correct: true} */
    @Test
    @DisplayName("GET /api/questions/1/validate/Paris → {correct: true}")
    void testValidateAnswer_Correct() throws Exception {
        when(quizService.isCorrectAnswer(1L, "Paris")).thenReturn(true);
        mockMvc.perform(get("/api/questions/1/validate/Paris"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(true));
    }

    /** Tester GET /api/questions/1/validate/Lyon → {correct: false} */
    @Test
    @DisplayName("GET /api/questions/1/validate/Lyon → {correct: false}")
    void testValidateAnswer_Incorrect() throws Exception {
        when(quizService.isCorrectAnswer(1L, "Lyon")).thenReturn(false);
        mockMvc.perform(get("/api/questions/1/validate/Lyon"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").value(false));
    }
}
