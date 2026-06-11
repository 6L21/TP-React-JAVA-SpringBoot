package com.kwiz.controller;

import com.kwiz.model.Player;
import com.kwiz.model.Question;
import com.kwiz.service.GameService;
import com.kwiz.service.PlayerService;
import com.kwiz.service.QuizService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/game")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;
    private final PlayerService playerService;
    private final QuizService quizService;

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "kwiz-game-api",
                "version", "1.0.0"
        ));
    }

    /**
     * Get game status - list all questions available
     */
    @GetMapping("/status")
    public ResponseEntity<?> getGameStatus() {
        try {
            List<Question> questions = quizService.getAllQuestions();
            return ResponseEntity.ok(Map.of(
                    "status", "active",
                    "totalQuestions", questions.size(),
                    "message", "Game is ready"
            ));
        } catch (Exception e) {
            log.error("Error getting game status", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Create a new player session
     */
    @PostMapping("/player")
    public ResponseEntity<?> createPlayer(@RequestBody Map<String, String> request) {
        try {
            String playerName = request.get("playerName");
            String sessionId = request.getOrDefault("sessionId", System.nanoTime() + "");
            
            Player player = playerService.createPlayer(playerName, sessionId);
            return ResponseEntity.status(HttpStatus.CREATED).body(player);
        } catch (Exception e) {
            log.error("Error creating player", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get all connected players
     */
    @GetMapping("/players")
    public ResponseEntity<?> getPlayers() {
        try {
            List<Player> players = playerService.getConnectedPlayers();
            return ResponseEntity.ok(players);
        } catch (Exception e) {
            log.error("Error getting players", e);
            return ResponseEntity.ok(List.of());
        }
    }

    /**
     * Get players count
     */
    @GetMapping("/players/count")
    public ResponseEntity<Map<String, Long>> getPlayersCount() {
        try {
            Long count = playerService.getConnectedPlayersCount();
            return ResponseEntity.ok(Map.of("connectedPlayers", count));
        } catch (Exception e) {
            return ResponseEntity.ok(Map.of("connectedPlayers", 0L));
        }
    }

    /**
     * Get leaderboard
     */
    @GetMapping("/leaderboard")
    public ResponseEntity<?> getLeaderboard() {
        try {
            List<Map<String, Object>> leaderboard = gameService.getLeaderboard();
            return ResponseEntity.ok(leaderboard);
        } catch (Exception e) {
            return ResponseEntity.ok(List.of());
        }
    }
}
