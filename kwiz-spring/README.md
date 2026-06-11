# 🎮 KWIZ — TP Spring Boot + React + MariaDB

Application de quiz multijoueur. Le backend est en Spring Boot (Java 21), le frontend en React 18,  
la persistance dans MariaDB via JPA.

---

## 📋 Structure du projet

```
kwiz-spring/                          ← Backend Spring Boot
└── src/main/java/com/kwiz/
    ├── KwizApplication.java          ✅ Point d'entrée
    ├── config/
    │   ├── CorsConfig.java           ✅ CORS (fourni)
    │   ├── SpaController.java        ✅ Fallback SPA (fourni)
    │   └── DataInitializer.java      ❌ TODO 1.2 — seed des questions
    ├── model/
    │   ├── JsonListConverter.java    ❌ TODO 1.1 — sérialisation JSON ↔ List<String>
    │   ├── Question.java             ✅ Entité JPA (fournie)
    │   ├── Player.java               ✅ Entité JPA (fournie)
    │   ├── Answer.java               ✅ Entité JPA (fournie)
    │   └── GameSession.java          ✅ Entité JPA (fournie)
    ├── repository/                   ✅ Tous les repositories fournis
    ├── service/
    │   ├── QuizService.java          ❌ TODO 2.1–2.5 — logique métier
    │   ├── PlayerService.java        ✅ Fourni
    │   └── GameService.java          ✅ Fourni (submitAnswer avec détection triche)
    ├── controller/
    │   ├── QuizController.java       ❌ TODO 3.1–3.4 — REST API
    │   └── GameController.java       ✅ Fourni
    └── exception/                    ✅ Handlers fournis

kwiz-react-src/client/src/            ← Frontend React
    ├── App.js                        ❌ TODO 4.1 — startGame()
    └── components/
        ├── home.js                   ✅ Fourni
        ├── questions.js              ❌ TODO 4.2/4.3 — handleSelect/handleSubmit
        └── results.js                ✅ Fourni
```

---

## 🚀 Démarrage

### Prérequis
- Java 21
- MariaDB (déjà installé et configuré — `kwiz_db` existe)
- Node.js 18+

### Lancer le backend

```bash
cd kwiz-spring
./mvnw.cmd spring-boot:run
```
→ Disponible sur `http://localhost:8080`

### Lancer le frontend en mode développement

```bash
cd kwiz-react-src/client
npm start
```
→ Disponible sur `http://localhost:3000` (proxy vers 8080)

### Lancer les deux ensemble

```bash
cd kwiz-react-src/client
npm run dev
```

---

## 📚 TODOs à implémenter — 4h

> Suivre l'ordre : chaque phase débloque la suivante.

### Phase 1 — JPA & Couche données (40 min)

| TODO | Fichier | Concept clé |
|---|---|---|
| **1.1** | `model/JsonListConverter.java` | `AttributeConverter` — sérialiser `List<String>` ↔ JSON en base |
| **1.2** | `config/DataInitializer.java` | `CommandLineRunner` — seed automatique au démarrage |

**Validation :** `curl http://localhost:8080/api/questions` → 500 (normal, TODO 3.1 pas encore fait)  
**Validation intermédiaire :** le serveur démarre sans `UnsupportedOperationException`

---

### Phase 2 — Service & Logique métier (50 min)

| TODO | Méthode | Concept clé |
|---|---|---|
| **2.1** | `QuizService.getAllQuestions()` | Spring Data — méthode dérivée (`findAllByOrderBy...`) |
| **2.2** | `QuizService.getQuestionById()` | `Optional.orElseThrow()` — exception métier |
| **2.3** | `QuizService.isValidAnswer()` | Validation côté serveur — `List.contains()` |
| **2.4** | `QuizService.isCorrectAnswer()` | Comparaison de chaînes — `String.equals()` |
| **2.5** | `QuizService.createQuestion()` | `repository.save()` |

**Validation :** `./mvnw.cmd test` → les 4 tests de `QuizServiceTests.java` doivent PASS

---

### Phase 3 — Controller & REST API (40 min)

| TODO | Endpoint | Concept clé |
|---|---|---|
| **3.1** | `GET /api/questions` | `ResponseEntity.ok()` — 200 |
| **3.2** | `GET /api/questions/{id}` | `@PathVariable` — 404 automatique via GlobalExceptionHandler |
| **3.3** | `POST /api/questions` | `ResponseEntity.status(CREATED).body()` — 201 |
| **3.4** | `GET /api/questions/{id}/validate/{answer}` | `Map.of()` — réponse JSON typée |

**Validation :**
```bash
curl http://localhost:8080/api/questions
# → liste JSON des questions

curl http://localhost:8080/api/questions/1/validate/Paris
# → {"correct":true} ou {"correct":false}
```

---

### Phase 4 — Frontend React (1h)

| TODO | Fichier | Concept clé |
|---|---|---|
| **4.1** | `App.js → startGame()` | `fetch` + `async/await` + `navigate()` |
| **4.2** | `questions.js → handleSelect()` | `useState` — mise à jour fonctionnelle |
| **4.3** | `questions.js → handleSubmit()` | `Array.reduce()` — calcul de score |

**Validation :** jeu fonctionnel sur `http://localhost:3000`

---

### Phase 5 — Rebuild (5 min)

Pour que `http://localhost:8080` serve aussi le nouveau frontend :

```bash
cd kwiz-react-src/client
npm run build
# Copier le contenu de build/ vers kwiz-spring/src/main/resources/static/
```

---

## 🔗 Endpoints REST

```
GET    /api/questions                         ← liste toutes les questions
GET    /api/questions/{id}                    ← une question par ID
POST   /api/questions                         ← créer une question (JSON body)
GET    /api/questions/{id}/validate/{answer}  ← {"correct": true/false}

POST   /api/game/players                      ← créer un joueur
GET    /api/game/players                      ← liste des joueurs connectés
GET    /api/game/leaderboard                  ← classement
```

---

## 📚 Concepts couverts

| Domaine | Concept |
|---|---|
| **MariaDB / JPA** | `@Entity`, `@Column`, `@GeneratedValue`, DDL auto |
| **JPA avancé** | `AttributeConverter` (JSON ↔ Java), `@Transactional` |
| **Spring Boot** | Injection de dépendances (`@RequiredArgsConstructor`) |
| **Spring Data** | Repository, méthode dérivée, `Optional.orElseThrow()` |
| **REST** | `@RestController`, `@GetMapping/@PostMapping`, `@PathVariable`, `ResponseEntity` |
| **Gestion d'erreurs** | `@RestControllerAdvice`, codes HTTP sémantiques (200/201/404/400) |
| **React** | `useState`, `fetch` + `async/await`, `navigate()`, `.reduce()` |

---

## 🔧 Debug

**Serveur ne démarre pas → `UnsupportedOperationException`**  
→ TODO 1.1 (`JsonListConverter`) pas encore implémenté.

**`GET /api/questions` → 500**  
→ TODO 3.1 (`QuizController.getAllQuestions`) pas encore implémenté.

**Liste de questions vide**  
→ TODO 1.2 (`DataInitializer`) pas encore implémenté.

**Clic "Démarrer" → alerte "TODO 4.1"**  
→ TODO 4.1 (`App.js startGame()`) pas encore implémenté.

**MariaDB ne répond pas**  
```bash
net start | findstr MariaDB
# Si absent :
net start "MariaDB"
```

---

## 🚨 Questions d'entretien couvertes par ce TP

| Question | Réponse dans le code |
|---|---|
| Pourquoi valider côté serveur ? | `GameService.submitAnswer()` — jamais faire confiance au client |
| Qu'est-ce qu'un `AttributeConverter` ? | `JsonListConverter` — mapper un type Java sur une colonne SQL |
| Différence `@Service` / `@Repository` / `@Controller` ? | Les 3 couches sont présentes et séparées |
| Pourquoi `Optional.orElseThrow()` ? | `QuizService.getQuestionById()` — fail fast, message d'erreur clair |
| Comment Spring génère-t-il les requêtes SQL ? | `findAllByOrderByOrderIndexAsc()` — méthode dérivée Spring Data |

