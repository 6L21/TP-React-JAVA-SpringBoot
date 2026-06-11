# 🎯 TOUS LES TODOs - Vue d'ensemble

Copie-colle ce fichier dans ton IDE pour avoir une checklist visuelle!

---

## ✅ PHASE 1: CRUD & Entités (3-4h)

### TODO 1.1 - Setup Spring Boot [⏱️ 30 min]
**Fichier:** `application.yml`
**Fait:** Installer MariaDB, créer la DB `kwiz_db`
**Test:** `curl http://localhost:8080/api/questions`
```yaml
datasource:
  url: jdbc:mariadb://localhost:3306/kwiz_db
  username: root
  password: YOUR_PASSWORD
```
- [ ] MariaDB en cours
- [ ] DB créée
- [ ] application.yml configuré
- [ ] Appli démarre

---

### TODO 1.2 - Question Entity & CRUD [⏱️ 1h]
**Fichiers:** `Question.java`, `QuestionRepository.java`, `QuizService.java`, `QuizController.java`

**Faire:**
```java
// Question.java: @Entity avec @Id, @Column, @OneToMany(answers)
@Entity
@Table(name = "questions")
public class Question {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String question;
    
    @Column(columnDefinition = "JSON")
    private String options; // ["Opt1","Opt2","Opt3"]
    
    @NotBlank
    private String correctAnswer;
}

// QuestionRepository: findAllByOrderByOrderIndexAsc()
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findAllByOrderByOrderIndexAsc();
}

// QuizService: getAllQuestions(), getQuestionById()
@Service
public class QuizService {
    public List<Question> getAllQuestions() {
        return questionRepository.findAllByOrderByOrderIndexAsc();
    }
}

// QuizController: GET /api/questions
@RestController
@RequestMapping("/questions")
public class QuizController {
    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions() {
        return ResponseEntity.ok(quizService.getAllQuestions());
    }
}
```

**Test:**
```bash
# Doit retourner un array vide [] ou les questions
curl http://localhost:8080/api/questions

# Créer une question
curl -X POST http://localhost:8080/api/questions \
  -H "Content-Type: application/json" \
  -d '{"question":"Test?","options":"[\"A\"]","correctAnswer":"A","orderIndex":1}'
```

- [ ] Entité Question créée
- [ ] Repository créé
- [ ] Service implémenté
- [ ] Controller fonctionnel
- [ ] GET /api/questions retourne des données
- [ ] POST /api/questions ajoute une question

---

### TODO 1.3 - Player Entity & Service [⏱️ 1h]
**Fichiers:** `Player.java`, `PlayerRepository.java`, `PlayerService.java`

**Faire:**
```java
// Player.java: @Entity avec @Id, @Column, @PrePersist
@Entity
@Table(name = "players")
public class Player {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    private String name;
    
    private String sessionId; // Du WebSocket
    
    @Column(nullable = false)
    private Boolean isConnected = true;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        lastActivityAt = LocalDateTime.now();
    }
}

// PlayerRepository
@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    Optional<Player> findBySessionId(String sessionId);
    List<Player> findByIsConnectedTrue();
    Long countByIsConnectedTrue();
}

// PlayerService
@Service
public class PlayerService {
    public Player createPlayer(String name, String sessionId) {
        // Créer et sauvegarder
    }
    
    public Player getPlayerBySessionId(String sessionId) {
        return playerRepository.findBySessionId(sessionId)
            .orElseThrow(() -> new ResourceNotFoundException(...));
    }
}
```

**Test:**
```bash
# Créer un joueur
curl -X POST http://localhost:8080/api/game/players \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","sessionId":"socket123"}'

# Lister les joueurs
curl http://localhost:8080/api/game/players

# Compter
curl http://localhost:8080/api/game/players/count
```

- [ ] Entité Player créée
- [ ] Repository avec 3 queries
- [ ] Service avec createPlayer
- [ ] POST /api/game/players fonctionne
- [ ] GET /api/game/players retourne les joueurs
- [ ] Données persisten en BDD

---

### TODO 1.4 - Answer Entity & Relationship [⏱️ 1h]
**Fichiers:** `Answer.java`, `AnswerRepository.java`

**Faire:**
```java
// Answer.java: @Entity avec @ManyToOne
@Entity
@Table(name = "answers", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"player_id", "question_id"}))
public class Answer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    
    @NotBlank
    private String playerAnswer;
    
    @Column(nullable = false)
    private Boolean isCorrect;
    
    @PrePersist
    protected void onCreate() {
        answeredAt = LocalDateTime.now();
        // TODO: Calculer isCorrect en comparant playerAnswer avec question.correctAnswer
    }
}

// AnswerRepository
@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findByQuestion(Question question);
    Optional<Answer> findByPlayerIdAndQuestionId(Long playerId, Long questionId);
    Long countByPlayerIdAndIsCorrectTrue(Long playerId);
}
```

**Test:**
```bash
# Après soumettre une réponse (voir Phase 2)
# Vérifier en BDD:
mysql -u root -p kwiz_db
SELECT * FROM answers;
```

- [ ] Entité Answer créée
- [ ] Relationships @ManyToOne configurées
- [ ] Unique constraint sur (player_id, question_id)
- [ ] Repository avec 3 queries
- [ ] isCorrect se calcule automatiquement

---

## ✅ PHASE 2: WebSocket & Temps Réel (3-4h)

### TODO 2.1 - WebSocket Configuration [⏱️ 30 min]
**Fichiers:** `WebSocketConfig.java`, `CorsConfig.java`

**Faire:**
```java
// WebSocketConfig.java
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry
            .addEndpoint("/ws")  // ws://localhost:8080/ws
            .setAllowedOrigins("http://localhost:3000")
            .withSockJS();
    }
    
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.setApplicationDestinationPrefixes("/app");
        registry.enableSimpleBroker("/topic");
    }
}

// CorsConfig.java
@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("http://localhost:3000")
            .allowedMethods("GET", "POST", "PUT", "DELETE")
            .allowCredentials(true);
    }
}
```

**Test:**
```bash
# Installer wscat
npm install -g wscat

# Se connecter
wscat -c ws://localhost:8080/ws
# Vous devez voir: "Connected"
```

- [ ] WebSocketConfig créé et annoté
- [ ] Endpoints enregistrés
- [ ] CORS configuré
- [ ] wscat se connecte avec succès

---

### TODO 2.2 - Handle Answers [⏱️ 1h]
**Fichiers:** `GameSocketHandler.java`, `GameService.java`

**Faire:**
```java
// GameSocketHandler.java
@Controller
public class GameSocketHandler {
    
    @MessageMapping("/game/answer")
    @SendTo("/topic/answers")
    public Map handleAnswer(Map<String, Object> message) {
        String playerSessionId = (String) message.get("playerSessionId");
        Long questionId = Long.parseLong(message.get("questionId").toString());
        String playerAnswer = (String) message.get("playerAnswer");
        
        try {
            Answer answer = gameService.submitAnswer(playerSessionId, questionId, playerAnswer);
            
            return Map.of(
                "status", "answer_received",
                "questionId", questionId,
                "isCorrect", answer.getIsCorrect()
            );
        } catch (Exception e) {
            return Map.of("status", "error", "message", e.getMessage());
        }
    }
}

// GameService.java
@Service
public class GameService {
    
    @Transactional
    public Answer submitAnswer(String playerSessionId, Long questionId, String playerAnswer) {
        Player player = playerService.getPlayerBySessionId(playerSessionId);
        Question question = quizService.getQuestionById(questionId);
        
        // Valider la réponse (voir TODO 3.1)
        if (!quizService.isValidAnswer(questionId, playerAnswer)) {
            throw new CheatingAttemptException("Invalid answer");
        }
        
        // Vérifier qu'on n'a pas déjà répondu
        if (answerRepository.findByPlayerIdAndQuestionId(player.getId(), questionId).isPresent()) {
            throw new CheatingAttemptException("Already answered");
        }
        
        // Créer et sauvegarder
        Answer answer = new Answer();
        answer.setPlayer(player);
        answer.setQuestion(question);
        answer.setPlayerAnswer(playerAnswer);
        answer.setIsCorrect(quizService.isCorrectAnswer(questionId, playerAnswer));
        
        return answerRepository.save(answer);
    }
}
```

**Test:**
```bash
wscat -c ws://localhost:8080/ws

# S'abonner aux réponses
SUBSCRIBE
id:1
destination:/topic/answers

# Envoyer une réponse
MESSAGE
id:2
destination:/app/game/answer
content-length:100

{"playerSessionId":"s1","questionId":1,"playerAnswer":"Paris"}
```

- [ ] GameSocketHandler créé avec @MessageMapping
- [ ] GameService.submitAnswer() implémenté
- [ ] Les réponses sont sauvegardées en BDD
- [ ] Broadcast fonctionne vers /topic/answers

---

### TODO 2.3 - GameSession Entity [⏱️ 30 min]
**Fichier:** `GameSession.java`

**Faire:**
```java
// GameSession.java
@Entity
@Table(name = "game_sessions")
public class GameSession {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    private GameStatus status = GameStatus.WAITING;
    
    private Integer currentQuestionIndex = 0;
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    private LocalDateTime endedAt;
    
    public enum GameStatus {
        WAITING, IN_PROGRESS, FINISHED
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
```

- [ ] Entité GameSession créée
- [ ] Enum GameStatus défini
- [ ] Timestamps configurés
- [ ] Peut sauvegarder en BDD

---

### TODO 2.4 - Handle Player Join [⏱️ 45 min]
**Fichier:** `GameSocketHandler.java`

**Faire:**
```java
// GameSocketHandler.java
@MessageMapping("/game/join")
@SendTo("/topic/players-list")
public Map handlePlayerJoin(Map<String, String> message) {
    String name = message.get("name");
    // TODO: Récupérer sessionId du client
    
    log.info("🎮 Player joining: {}", name);
    
    // Créer ou mettre à jour le joueur
    Player player = playerService.createPlayer(name, sessionId);
    
    // Retourner la liste mise à jour
    List<Player> players = playerService.getConnectedPlayers();
    
    return Map.of(
        "status", "player_joined",
        "players", players
    );
}
```

**Test:**
```bash
# 2 terminaux
# Terminal 1:
wscat -c ws://localhost:8080/ws

# Terminal 2:
wscat -c ws://localhost:8080/ws

# T1: S'abonner
SUBSCRIBE
id:1
destination:/topic/players-list

# T2: Rejoindre
MESSAGE
id:1
destination:/app/game/join
content-length:20

{"name":"Alice"}

# T1: Doit recevoir la nouvelle liste!
```

- [ ] handlePlayerJoin implémenté
- [ ] Broadcast vers /topic/players-list
- [ ] Les deux clients reçoivent la liste

---

### TODO 2.5 - Handle Game Launch [⏱️ 1h]
**Fichiers:** `GameSocketHandler.java`, `GameService.java`

**Faire:**
```java
// GameSocketHandler.java
@MessageMapping("/game/launch")
@SendTo("/topic/game-start")
public Map handleGameLaunch(Map<String, String> message) {
    log.info("🚀 Game launched!");
    
    // TODO: Vérifier droits (admin)
    
    // Mettre à jour la session de jeu
    // gameSession.setStatus(GameStatus.IN_PROGRESS);
    // gameSession.setCurrentQuestionIndex(0);
    
    return Map.of("status", "game_started");
}

// GameService.java
@Transactional(readOnly = true)
public boolean hasAllPlayersAnswered(Long questionId) {
    Long connectedPlayers = playerService.getConnectedPlayersCount();
    
    // Compter les réponses uniques pour cette question
    // TODO: Implémenter
    
    return false;
}
```

**Test:**
```bash
# Tous les clients s'abonnent
SUBSCRIBE
id:1
destination:/topic/game-start

# Un client lance
MESSAGE
id:2
destination:/app/game/launch
content-length:2

{}

# Tous reçoivent game_started
```

- [ ] handleGameLaunch implémenté
- [ ] Tous les clients reçoivent la notification
- [ ] hasAllPlayersAnswered() retourne true/false

---

## ✅ PHASE 3: Sécurité & Tests (2-3h)

### TODO 3.1 - Valider les réponses [⏱️ 1h]
**Fichiers:** `QuizService.java`, `GameService.java`, `GlobalExceptionHandler.java`

**Faire:**
```java
// QuizService.java
@Transactional(readOnly = true)
public boolean isValidAnswer(Long questionId, String answer) {
    Question question = getQuestionById(questionId);
    
    // Parser les options JSON: ["Opt1","Opt2","Opt3"]
    // ObjectMapper mapper = new ObjectMapper();
    // List<String> options = mapper.readValue(question.getOptions(), List.class);
    
    // TODO: Implémenter
    // return options.contains(answer);
    
    return false;
}

// GameService.java
// (Voir TODO 2.2 pour l'appel à isValidAnswer)

// GlobalExceptionHandler.java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(CheatingAttemptException.class)
    public ResponseEntity handleCheating(CheatingAttemptException ex) {
        return ResponseEntity.status(403).body(
            Map.of("status", "forbidden", "message", ex.getMessage())
        );
    }
}
```

**Test:**
```bash
# Réponse invalide
curl -X POST http://localhost:8080/api/game/answer \
  -H "Content-Type: application/json" \
  -d '{"playerSessionId":"s1","questionId":1,"playerAnswer":"INVALID"}'

# Doit retourner 403 Forbidden!
```

- [ ] isValidAnswer() parse les options JSON
- [ ] Réponses invalides sont rejetées
- [ ] CheatingAttemptException levée
- [ ] GlobalExceptionHandler retourne 403

---

### TODO 3.2 - GlobalExceptionHandler [⏱️ 30 min]
**Fichier:** `GlobalExceptionHandler.java`

**Faire:** Compléter la classe
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity handleValidationExceptions(...) { ... }
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity handleResourceNotFoundException(...) { ... }
    
    @ExceptionHandler(CheatingAttemptException.class)
    public ResponseEntity handleCheatingAttempt(...) { ... }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity handleGenericException(...) { ... }
}
```

- [ ] 4 handlers implémentés
- [ ] Codes HTTP corrects (400, 403, 404, 500)
- [ ] Messages clairs retournés

---

### TODO 3.3 - Detect Cheating [⏱️ 1h]
**Fichier:** `GameService.java`

**Faire:** Améliorer submitAnswer()
```java
@Transactional
public Answer submitAnswer(...) {
    // ✅ Déjà fait dans TODO 2.2
    // 1. Vérifier question existe
    // 2. Vérifier réponse valide
    // 3. Vérifier pas double réponse
    
    // Ajouter:
    if (has_already_answered) {
        log.warn("⚠️ CHEATING: Double answer from {}", playerSessionId);
        throw new CheatingAttemptException("Already answered this question");
    }
}
```

**Test:**
```bash
# Répondre 1ère fois
curl -X POST ... -d '{"answer":"Paris"}'
# ✅ Accepté

# Répondre 2e fois à la même Q
curl -X POST ... -d '{"answer":"Berlin"}'
# ❌ 403 Forbidden: "Already answered"
```

- [ ] Double réponse rejetée
- [ ] Tentatives loggées
- [ ] 403 Forbidden retourné

---

### TODO 3.4 - Logging [⏱️ 30 min]
**Fichier:** `GameService.java` et autres

**Faire:** Ajouter des logs partout
```java
log.warn("⚠️ CHEATING ATTEMPT: {}", reason);
log.info("✅ Answer accepted from player {}", playerId);
log.error("❌ Error: {}", errorMsg);
```

- [ ] Logs des tentatives suspectes
- [ ] Logs des actions OK
- [ ] Logs des erreurs

---

### TODO 3.5 - Tests Unitaires [⏱️ 1h]
**Fichier:** `QuizServiceTests.java`

**Faire:** Tous les tests doivent passer
```bash
mvn test
```

**Tests à implémenter:**
1. ✅ Get question by ID
2. ✅ Throw exception si question not found
3. ✅ Validate correct answer
4. ✅ Reject incorrect answer

- [ ] 4 tests écrits
- [ ] `mvn test` retourne 4 PASS
- [ ] Coverage > 80%

---

## ✅ PHASE 4: Features Avancées (OPTIONNEL)

### TODO 4.1 - Score Calculation [⏱️ 1h]
**Fichier:** `GameService.java`

```java
@Transactional(readOnly = true)
public Map<String, Object> getPlayerScore(Long playerId) {
    Long correctAnswers = answerRepository.countByPlayerIdAndIsCorrectTrue(playerId);
    
    // TODO: Ajouter bonus temps
    // si responseTime < 5 sec: +2 points
    
    return Map.of("correctAnswers", correctAnswers);
}
```

- [ ] Compter les bonnes réponses
- [ ] Ajouter bonus temps
- [ ] Retourner le score total

---

### TODO 4.2 - Leaderboard [⏱️ 1h]
**Fichier:** `GameService.java`

```java
@Transactional(readOnly = true)
public List<Map<String, Object>> getLeaderboard() {
    List<Player> players = playerService.getConnectedPlayers();
    
    return players.stream()
        .map(player -> Map.of(
            "playerName", player.getName(),
            "score", getPlayerScore(player.getId())
        ))
        .sorted(byScore)
        .collect(toList());
}
```

**Test:**
```bash
curl http://localhost:8080/api/game/leaderboard
```

- [ ] GET /api/game/leaderboard fonctionne
- [ ] Trié par score décroissant
- [ ] Tous les joueurs listés

---

### TODO 4.3 - Pagination [⏱️ 45 min]
**Fichiers:** `QuestionRepository.java`, `QuizController.java`

```java
// Repository
Page<Question> findAll(Pageable pageable);

// Controller
@GetMapping
public ResponseEntity<Page<Question>> getAllQuestions(
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
    
    return ResponseEntity.ok(quizService.getAllQuestions(
        PageRequest.of(page, size)
    ));
}
```

**Test:**
```bash
curl "http://localhost:8080/api/questions?page=0&size=5"
```

- [ ] GET /api/questions?page=X&size=Y fonctionne
- [ ] Retourne Page avec metadata

---

### TODO 4.4 - GameHistory [⏱️ 1h30]
**Fichiers:** `GameHistory.java`, `GameHistoryRepository.java`, `GameService.java`

```java
@Entity
@Table(name = "game_histories")
public class GameHistory {
    @Id @GeneratedValue
    private Long id;
    
    @ManyToMany
    private List<Player> players;
    
    private LocalDateTime playedAt;
    private Integer winnerId;
}
```

- [ ] Entité GameHistory créée
- [ ] Sauvegarder chaque partie
- [ ] Pouvoir rejouer une partie

---

### TODO 4.5 - Rate Limiting [⏱️ 30 min]
**Fichier:** `GameService.java`

```java
// Max 1 réponse par seconde par joueur
if (lastAnswerTime + 1000 > System.currentTimeMillis()) {
    throw new RateLimitException("Too fast!");
}
```

- [ ] Max 1 réponse/sec par joueur
- [ ] 429 Too Many Requests si limite atteinte

---

## 🎉 Résumé

```
Phase 1 (CRUD):     ████████░░  [3-4h]
Phase 2 (WebSocket):[████████░░  [3-4h]
Phase 3 (Sécurité): ██████░░░░  [2-3h]
Phase 4 (Avancé):   ██░░░░░░░░  [3-4h] ← OPTIONNEL

Total Junior:       ~8-10 heures
Total Complet:      ~15-16 heures
```

---

**Bon courage! 🚀**
