# 📌 QUICK START - 10 Concepts Clés pour l'Entretien

Impression et mémorise ces 10 concepts avant ton entretien!

---

## 1️⃣ JPA vs SQL

**Question:** "Pourquoi JPA au lieu de requêtes SQL?"

**Réponse:**
```
JPA = Abstraction sur la BDD
- Automatise les queries (findById, findAll, etc.)
- Gère les relationships (@OneToMany, @ManyToOne)
- Type-safe (Java Objects, pas strings)
- Portable (MySQL, MariaDB, PostgreSQL sans changer le code)

SQL = Plus bas niveau
- Plus contrôle
- Meilleures perfs si query complexe
```

**Code:**
```java
// JPA (1 ligne):
List<Player> players = playerRepository.findByIsConnectedTrue();

// SQL équivalent:
SELECT * FROM players WHERE is_connected = true;
```

---

## 2️⃣ @Service vs @Controller

**Question:** "Pourquoi avoir QuizService ET QuizController?"

**Réponse:**
```
SEPARATION OF CONCERNS:

Controller = Reçoit les requêtes HTTP, retourne JSON
Service    = Contient la LOGIQUE MÉTIER

Avantages:
- Controller reste simple
- Service peut être réutilisé (API REST + WebSocket + batch)
- Facile à tester (mocker le service)

Mauvais pattern: Mettre la logique dans le controller
```

**Code:**
```java
@Service
public class QuizService {
    // Logique métier
    public boolean isCorrectAnswer(Long questionId, String answer) { ... }
}

@Controller
public class QuizController {
    @GetMapping
    public ResponseEntity getQuestions() {
        // Juste dispatcher à QuizService
        return quizService.getAllQuestions();
    }
}
```

---

## 3️⃣ Validation côté Serveur

**Question:** "Pourquoi valider au serveur si le front valide?"

**Réponse:**
```
Le client = TERRITOIRE ENNEMI

Quelqu'un peut:
- Modifier le JavaScript
- Envoyer directement des requêtes HTTP
- Utiliser Postman/cURL pour envoyer n'importe quoi

LE SERVEUR = SOURCE DE VÉRITÉ

Donc:
✅ TOUJOURS valider au serveur
✅ Valider avec des méthodes implicites (enums, checks)
❌ JAMAIS faire confiance au client
```

**Code:**
```java
// ✅ BON:
if (!quizService.isValidAnswer(questionId, answer)) {
    throw new CheatingAttemptException("Invalid answer");
}

// ❌ MAUVAIS:
// Faire confiance directement à ce que envoie le client
answer = request.getAnswer(); // Et voilà!
```

---

## 4️⃣ @Transactional pour Race Conditions

**Question:** "Comment tu géres 2 joueurs qui répondent en même temps?"

**Réponse:**
```
Race condition = Même donnée modifiée simultanément

Exemple:
- Alice et Bob répondent à Q1 en même temps
- Sans synchronisation, peut avoir des bugs

Solution: @Transactional
- Verrouille la donnée
- Atomicité garantie (tout ou rien)
```

**Code:**
```java
@Transactional  // ← Atomicité garantie!
public Answer submitAnswer(String playerId, Long questionId, String answer) {
    // Vérifier qu'on n'a pas déjà répondu
    if (answerRepository.findByPlayerIdAndQuestionId(...).isPresent()) {
        throw new CheatingAttemptException(...);
    }
    // Sauvegarder
    return answerRepository.save(...);
}
```

---

## 5️⃣ WebSocket vs REST Polling

**Question:** "Pourquoi WebSocket au lieu de Polling?"

**Réponse:**
```
Polling (REST):
- Client demande toutes les 2 sec: "Y a du nouveau?"
- 99% des requêtes sont vides
- Latence: 2 sec
- Charge serveur: HAUTE
- Pour un quiz: ❌ Mauvais UX

WebSocket (Push):
- Serveur envoie directement quand y a du nouveau
- Zéro requêtes inutiles
- Latence: <100ms
- Charge serveur: Basse
- Pour un quiz: ✅ Parfait
```

**Chiffres:**
```
10 joueurs polling toutes les 2 sec
= 300 requêtes/min
= 18 000 requêtes/heure

10 joueurs avec WebSocket
= ~50-100 events/min (que du vrai changement)
= 100x moins!
```

---

## 6️⃣ Repository Pattern

**Question:** "Pourquoi QuestionRepository?"

**Réponse:**
```
Repository = Abstraction pour accéder à la BDD

Avantages:
- Centralise les queries
- Facile à mocker en tests
- Changerait la BDD? Juste changer le repo
- Syntaxe propre
```

**Code:**
```java
// Sans repository:
Session session = sessionFactory.openSession();
Query q = session.createQuery("FROM Question Q WHERE Q.id = ?");
q.setParameter(0, id);
return q.uniqueResult();  // ❌ Lourd

// Avec repository:
return questionRepository.findById(id);  // ✅ Clean
```

---

## 7️⃣ Exception Handling Global

**Question:** "Comment tu géres les erreurs?"

**Réponse:**
```
Au lieu que chaque controller gère les erreurs:
→ Créer un @ControllerAdvice qui les centralise

Avantages:
- Format JSON cohérent
- Codes HTTP appropriés (400, 403, 404, 500)
- Logging centralisé
- Facile à versionner l'API
```

**Code:**
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity handleNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.status(404).body(
            Map.of("error", "Not found", "message", ex.getMessage())
        );
    }
    
    @ExceptionHandler(CheatingAttemptException.class)
    public ResponseEntity handleCheating(CheatingAttemptException ex) {
        return ResponseEntity.status(403).body(
            Map.of("error", "Forbidden", "message", "Cheating detected!")
        );
    }
}
```

---

## 8️⃣ @MessageMapping pour WebSocket

**Question:** "Comment ça marche le WebSocket?"

**Réponse:**
```
Client WebSocket:
1. Se connecte à /ws
2. Envoie un message vers /app/game/answer
3. Serveur reçoit via @MessageMapping

Serveur traite:
1. Valide la réponse
2. Sauvegarde en BDD
3. Broadcaster à TOUS via @SendTo("/topic/answers")

TOUS les clients reçoivent la mise à jour
```

**Code:**
```java
@Controller
public class GameSocketHandler {
    
    // Recevoir
    @MessageMapping("/game/answer")
    @SendTo("/topic/answers")  // ← Broadcast à tous!
    public Map handleAnswer(Map message) {
        // Traiter
        Answer answer = gameService.submitAnswer(...);
        // Retourner automatiquement envoyé à /topic/answers
        return Map.of("status", "ok");
    }
}
```

---

## 9️⃣ Testing avec Mockito

**Question:** "Comment tu testes une API?"

**Réponse:**
```
3 niveaux de test:

1. UNITAIRE (Service)
   - Mocker les dépendances
   - Tester la logique métier

2. INTÉGRATION (Controller + Service + DB)
   - Vraie DB de test
   - Vérifier les flows

3. END-TO-END (Front + Back)
   - Vrai navigateur
   - Vrai serveur
   - Scénarios complets
```

**Code:**
```java
@Test
void testIsCorrectAnswer() {
    // Arrange
    when(questionRepository.findById(1L))
        .thenReturn(Optional.of(new Question(1L, ..., "Paris")));
    
    // Act
    boolean correct = quizService.isCorrectAnswer(1L, "Paris");
    
    // Assert
    assertTrue(correct);
}
```

---

## 🔟 Architecture finale

**Question:** "Dessine-moi ton archi"

**Réponse:**
```
┌─────────────────────────────────────────────────┐
│         FRONTEND REACT (localhost:3000)         │
│  - Questions affichées en temps réel           │
│  - Votes des autres joueurs (WebSocket)        │
│  - Leaderboard après chaque partie             │
└─────────────────────────────────────────────────┘
                      ↕ HTTP + WebSocket
┌─────────────────────────────────────────────────┐
│      BACKEND SPRING BOOT (localhost:8080)      │
│                                                 │
│  Controllers (REST API)                        │
│      ↓                                          │
│  Services (Logique métier + Validation)        │
│      ↓                                          │
│  Repositories (JPA)                            │
│      ↓                                          │
│  Base de Données (MariaDB)                     │
│                                                 │
│  WebSocket Handler (STOMP)                     │
│      ↓                                          │
│  Broadcast messages en temps réel              │
└─────────────────────────────────────────────────┘
                      ↕ JDBC
┌─────────────────────────────────────────────────┐
│    MARIADB (Questions, Players, Answers)       │
└─────────────────────────────────────────────────┘

Data Flow pour une réponse:
1. Client envoie réponse WebSocket
2. @MessageMapping reçoit
3. GameService valide (sécurité!)
4. AnswerRepository sauvegarde en BDD
5. Broadcaster à /topic/answers
6. TOUS les clients reçoivent mise à jour
```

---

## 📚 Questions classiques + réponses

**Q1: Pourquoi Spring Boot?"**
→ Conventions over configuration. Démarre rapido, scalable, communauté massive.

**Q2: Comment tu scales à 10k utilisateurs?**
→ Message broker (RabbitMQ/Kafka), cache (Redis), database cluster, load balancer.

**Q3: Tu aurais des failles de sécurité?"**
→ Oui! J'ai trouvé et fixé la validation côté serveur. Les options invalides doivent être rejetées.

**Q4: Différence JPA vs Hibernate?**
→ JPA = Spécification (l'interface), Hibernate = Implémentation (le moteur).

**Q5: Pourquoi @Transactional est important?**
→ Pour l'atomicité. Soit tout s'exécute, soit rien. Évite les race conditions.

---

## ✅ Checklist avant l'entretien

- [ ] Je peux expliquer les 10 concepts ci-dessus
- [ ] Je peux montrer le code source
- [ ] Je peux faire tourner l'appli live
- [ ] Je peux expliquer une faille que j'ai trouvée
- [ ] Je peux dire pourquoi j'ai choisi telle techno
- [ ] Je connais les limitations de mon code
- [ ] Je peux proposer des améliorations

---

**Tu as ça, c'est bon pour l'entretien! 🚀**
