package com.kwiz.controller;

import com.kwiz.model.Badge;
import com.kwiz.model.Player;
import com.kwiz.repository.PlayerRepository;
import com.kwiz.service.BadgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller exposant les endpoints liés aux badges et au rang d'un joueur.
 */
@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class BadgeController {

    private final BadgeService badgeService;
    private final PlayerRepository playerRepository;

    @GetMapping("/{name}/badges")
    public ResponseEntity<List<Badge>> getBadges(@PathVariable String name) {
        return ResponseEntity.ok(badgeService.computeBadges(name));
    }

    @GetMapping("/{name}/rank")
    public ResponseEntity<Map<String, Object>> getRank(@PathVariable String name) {
        int rank = badgeService.computeRank(name);
        long totalPlayers = playerRepository.count();

        Map<String, Object> resp = new HashMap<>();
        resp.put("name", name);
        resp.put("rank", rank);
        resp.put("totalPlayers", totalPlayers);

        return ResponseEntity.ok(resp);
    }
}
