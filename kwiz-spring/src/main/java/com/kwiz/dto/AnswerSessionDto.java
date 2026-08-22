package com.kwiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerSessionDto {
    private String sessionId;
    private LocalDateTime lastAnsweredAt;
    private java.util.List<AnswerResponseDto> answers;
}
