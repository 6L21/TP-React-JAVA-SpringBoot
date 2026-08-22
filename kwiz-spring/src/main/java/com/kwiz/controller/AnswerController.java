package com.kwiz.controller;

import com.kwiz.dto.AnswerRequestDto;
import com.kwiz.dto.AnswerSessionDto;
import com.kwiz.service.AnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerService answerService;

    @PostMapping("/batch")
    public ResponseEntity<?> saveBatch(@RequestBody List<AnswerRequestDto> requests) {
        // TODO: Recevoir une liste de réponses et les enregistrer en batch via le service.
        return ResponseEntity.ok().build();
    }
}
