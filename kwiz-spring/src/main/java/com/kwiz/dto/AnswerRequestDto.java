package com.kwiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerRequestDto {
    private String playerName;
    private String sessionId;
    private Long questionId;
    private String answerGiven;
    private Boolean correct;
}
