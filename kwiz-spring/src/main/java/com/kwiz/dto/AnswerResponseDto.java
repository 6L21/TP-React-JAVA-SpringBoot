package com.kwiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerResponseDto {
    private Long questionId;
    private String question;
    private String playerAnswer;
    private String correctAnswer;
    private Boolean correct;
    private String sessionId;
    private LocalDateTime answeredAt;
}
