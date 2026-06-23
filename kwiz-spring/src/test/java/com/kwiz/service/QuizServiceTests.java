package com.kwiz.service;

import com.kwiz.model.Question;
import com.kwiz.repository.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * TODO 3.5: Tests unitaires pour QuizService
 * 
 * Concepts:
 * - @Mock: Crée un mock du repository
 * - @InjectMocks: Injecte les mocks dans le service
 * - assertTrue/assertFalse/assertThrows: Assertions
 * - when(...).thenReturn(...): Configuration du mock
 * 
 * À exécuter: mvn test
 */
@DisplayName("QuizService Tests")
public class QuizServiceTests {

    @Mock
    private QuestionRepository questionRepository;

    @InjectMocks
    private QuizService quizService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * TODO 3.5: Test 1 - Récupérer une question existante
     */
    @Test
    @DisplayName("Should return question when ID is valid")
    void testGetQuestionById_ValidId() {
        // Arrange
        Long questionId = 1L;
        Question mockQuestion = new Question();
        mockQuestion.setId(questionId);
        mockQuestion.setQuestion("What is 2+2?");
        
        when(questionRepository.findById(questionId))
                .thenReturn(Optional.of(mockQuestion));

        // Act
        Question result = quizService.getQuestionById(questionId);

        // Assert
        assertNotNull(result);
        assertEquals(questionId, result.getId());
        assertEquals("What is 2+2?", result.getQuestion());
        verify(questionRepository, times(1)).findById(questionId);
    }

    /**
     * TODO 3.5: Test 2 - Exception quand question n'existe pas
     */
    @Test
    @DisplayName("Should throw ResourceNotFoundException when question not found")
    void testGetQuestionById_InvalidId() {
        // Arrange
        Long invalidId = 999L;
        when(questionRepository.findById(invalidId))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            quizService.getQuestionById(invalidId);
        });
    }

    /**
     * TODO 3.5: Test 3 - Valider une bonne réponse
     */
    @Test
    @DisplayName("Should validate correct answer")
    void testIsCorrectAnswer_ValidAnswer() {
        // Arrange
        Long questionId = 1L;
        String correctAnswer = "4";
        
        Question mockQuestion = new Question();
        mockQuestion.setId(questionId);
        mockQuestion.setCorrectAnswer(correctAnswer);
        
        when(questionRepository.findById(questionId))
                .thenReturn(Optional.of(mockQuestion));

        // Act
        boolean isCorrect = quizService.isCorrectAnswer(questionId, correctAnswer);

        // Assert
        assertTrue(isCorrect);
    }

    /**
     * TODO 3.5: Test 4 - Valider une mauvaise réponse
     */
    @Test
    @DisplayName("Should reject incorrect answer")
    void testIsCorrectAnswer_InvalidAnswer() {
        // Arrange
        Long questionId = 1L;
        String correctAnswer = "4";
        String wrongAnswer = "5";
        
        Question mockQuestion = new Question();
        mockQuestion.setId(questionId);
        mockQuestion.setCorrectAnswer(correctAnswer);
        
        when(questionRepository.findById(questionId))
                .thenReturn(Optional.of(mockQuestion));

        // Act
        boolean isCorrect = quizService.isCorrectAnswer(questionId, wrongAnswer);

        // Assert
        assertFalse(isCorrect);
    }

    // -------------------------------------------------------------------------
    // TODO 7.1 — Ajouter ici les tests pour getAllQuestions() et isValidAnswer()
    // -------------------------------------------------------------------------

    /**
     * TODO 7.1a — Tester getAllQuestions()
     *
     * Pattern AAA :
     * Arrange : when(questionRepository.findAllByOrderByOrderIndexAsc()).thenReturn(List.of(q1, q2))
     * Act     : List<Question> result = quizService.getAllQuestions()
     * Assert  : assertEquals(2, result.size())
     *           assertEquals("Q1?", result.get(0).getQuestion())
     *           verify(questionRepository, times(1)).findAllByOrderByOrderIndexAsc()
     */
    @Test
    @DisplayName("Should return all questions ordered by index")
    void testGetAllQuestions_ReturnsList() {
        Question q1 = new Question();
        q1.setQuestion("Q1?");
        q1.setOrderIndex(1);
        Question q2 = new Question();
        q2.setQuestion("Q2?");
        q2.setOrderIndex(2);

        when(questionRepository.findAllByOrderByOrderIndexAsc())
                .thenReturn(List.of(q1, q2));

        List<Question> result = quizService.getAllQuestions();
        
        assertEquals(2, result.size());
        assertEquals("Q1?", result.get(0).getQuestion());
        verify(questionRepository, times(1)).findAllByOrderByOrderIndexAsc();
    }

    /**
     * TODO 7.1b — Tester isValidAnswer() : réponse dans les options → true
     *
     * Arrange : question avec options ["Paris", "Lyon"] ; mock findById
     * Act     : isValidAnswer(id, "Paris") et isValidAnswer(id, "Lyon")
     * Assert  : assertTrue pour les deux + assertFalse pour "Berlin"
     */
    @Test
    @DisplayName("Should return true when answer is in options")
    void testIsValidAnswer_AnswerInOptions() {
        Long questionId = 1L;
        Question mockQuestion = new Question();
        mockQuestion.setId(questionId);
        mockQuestion.setOptions(List.of("Paris", "Lyon"));
        
        when(questionRepository.findById(questionId))
                .thenReturn(Optional.of(mockQuestion));

        assertTrue(quizService.isValidAnswer(questionId, "Paris"));
        assertTrue(quizService.isValidAnswer(questionId, "Lyon"));
        assertFalse(quizService.isValidAnswer(questionId, "Berlin"));
    }

    /**
     * TODO 7.1c — Tester isValidAnswer() : réponse null → false
     *
     * Arrange : question avec options non-null ; mock findById
     * Act     : isValidAnswer(id, null)
     * Assert  : assertFalse
     */
    @Test
    @DisplayName("Should return false when answer is null")
    void testIsValidAnswer_NullAnswer() {
        Long questionId = 1L;
        Question mockQuestion = new Question();
        mockQuestion.setId(questionId);
        mockQuestion.setOptions(List.of("Paris", "Lyon"));
        
        when(questionRepository.findById(questionId))
                .thenReturn(Optional.of(mockQuestion));

        assertFalse(quizService.isValidAnswer(questionId, null)); 
    }
}
