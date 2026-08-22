package com.kwiz.service;

import com.kwiz.dto.AnswerRequestDto;
import com.kwiz.dto.AnswerResponseDto;
import com.kwiz.dto.AnswerSessionDto;
import com.kwiz.model.Answer;
import com.kwiz.model.Player;
import com.kwiz.model.Question;
import com.kwiz.repository.AnswerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final QuizService quizService;
    private final PlayerService playerService;

    @Transactional
    public List<Answer> saveBatch(List<AnswerRequestDto> requests) {
        // TODO: Enregistrer en une seule opération la liste des réponses fournies (batch).
        return java.util.Collections.emptyList();
    }

    @Transactional(readOnly = true)
    public List<AnswerSessionDto> getAnswersByPlayerGrouped(String playerName) {
        // TODO: Récupérer l'historique des réponses d'un joueur, groupé par session et trié du plus récent au plus ancien.
        return java.util.Collections.emptyList();
    }

    // small helper to find last answeredAt in a list
    private static class LocalDateTimeWrapper {
        private java.time.LocalDateTime lastAnsweredAt = java.time.LocalDateTime.MIN;
        LocalDateTimeWrapper(List<Answer> answers) {
            // helper removed for exercise
        }
        java.time.LocalDateTime getLastAnsweredAt() { return lastAnsweredAt; }
    }
}
