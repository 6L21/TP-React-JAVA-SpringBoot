package com.kwiz.service;

import com.kwiz.exception.ResourceNotFoundException;
import com.kwiz.model.Badge;
import com.kwiz.model.Player;
import com.kwiz.repository.PlayerRepository;
import com.kwiz.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Service fournissant le calcul des badges de performance et du rang d'un joueur.
 */
@Service
public class BadgeService {

    private final PlayerRepository playerRepository;
    private final QuestionRepository questionRepository;

    // Se conserve l'ordre d'insertion (du plus bas au plus élevé)
    private static final Map<String, Integer> THRESHOLDS = new LinkedHashMap<>();

    static {
        THRESHOLDS.put("DEBUTANT", 0);
        THRESHOLDS.put("BRONZE", 25);
        THRESHOLDS.put("ARGENT", 50);
        THRESHOLDS.put("OR", 75);
        THRESHOLDS.put("PARFAIT", 100);
    }

    public BadgeService(PlayerRepository playerRepository, QuestionRepository questionRepository) {
        this.playerRepository = playerRepository;
        this.questionRepository = questionRepository;
    }

    public List<Badge> computeBadges(String playerName) {
        if (playerName == null || playerName.isBlank()) {
            // évite NPE plus bas si on appelait playerName.trim() ou equals
            throw new IllegalArgumentException("Le nom du joueur est requis");
        }

        Player player = playerRepository.findByName(playerName)
                .orElseThrow(() -> new ResourceNotFoundException("Joueur introuvable: " + playerName));
        
        int totalQuestions = (int) questionRepository.count();
        int playerScore = player.getScore() != null ? player.getScore() : 0;
        int completionPercentage = totalQuestions == 0 ? 0 : (playerScore * 100) / totalQuestions;
        List<Badge> earnedBadges = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : THRESHOLDS.entrySet()) {
            String code = entry.getKey();
            int threshold = entry.getValue();
            if (completionPercentage >= threshold) {
                earnedBadges.add(buildBadge(code));
            }
        }

        return earnedBadges;
    }

    public int computeRank(String playerName) {
        if (playerName == null || playerName.isBlank()) {
            throw new IllegalArgumentException("Le nom du joueur est requis");
        }

        List<Player> ranked = playerRepository.findAllByOrderByScoreDesc();
        for (int i = 0; i < ranked.size(); i++) {
            if (ranked.get(i).getName().equalsIgnoreCase(playerName)) {
                return i + 1;
            }
        }
        throw new ResourceNotFoundException("Joueur introuvable: " + playerName);
        
    }

    private Badge buildBadge(String code) {
        switch (code) {
            case "BRONZE":
                return new Badge("BRONZE", "Bronze", "Atteint au moins 25% des questions");
            case "ARGENT":
                return new Badge("ARGENT", "Argent", "Atteint au moins 50% des questions");
            case "OR":
                return new Badge("OR", "Or", "Atteint au moins 75% des questions");
            case "PARFAIT":
                return new Badge("PARFAIT", "Parfait", "100% des questions réussies");
            case "DEBUTANT":
            default:
                return new Badge("DEBUTANT", "Débutant", "Badge de départ (0% requis)");
        }
    }
}
