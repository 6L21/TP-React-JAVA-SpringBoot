# 📋 TRAINING CHECKLIST - KWIZ Spring Boot + React

## 🎯 Objectif
Implémenter toutes les TODOs pour maîtriser Spring Boot, JPA, REST API et React.  
Temps estimé: **4h** (en suivant l'ordre ci-dessous)

## ✅ Déjà fourni (pas à toucher)
- MariaDB installé, `kwiz_db` créé, `application.yml` configuré → le serveur démarre
- `Question.java`, `Player.java`, `Answer.java`, `GameSession.java` — entités JPA complètes
- `QuestionRepository`, `PlayerRepository`, `AnswerRepository` — repositories complets
- `PlayerService.java` — toutes les méthodes implémentées
- `GlobalExceptionHandler.java` — tous les handlers implémentés
- `GameService.submitAnswer()` — implémenté avec détection de triche
- `SpaController.java`, `CorsConfig.java` — configuration complète

---

## PHASE 1: JPA — Couche données (40 min)

> **Prérequis:** lancer MariaDB avant de démarrer le serveur.

- [X] **TODO 1.1** — `JsonListConverter.java` (20 min)
  - Fichier : `src/main/java/com/kwiz/model/JsonListConverter.java`
  - [X] `convertToDatabaseColumn(List<String> list)` → sérialiser en JSON avec `MAPPER.writeValueAsString(list)` ; retourner `"[]"` si null
  - [X] `convertToEntityAttribute(String json)` → désérialiser avec `MAPPER.readValue(json, new TypeReference<List<String>>() {})`
  - Test : `./mvnw.cmd spring-boot:run` doit démarrer sans exception

- [X] **TODO 1.2** — `DataInitializer.java` (20 min)
  - Fichier : `src/main/java/com/kwiz/config/DataInitializer.java`
  - [X] Créer une liste de 5 questions avec `new Question(null, "...", List.of(...), "réponse", ordre)`
  - [X] Appeler `questionRepository.saveAll(questions)`
  - Test : `curl http://localhost:8080/api/questions` doit retourner 5 questions (JSON)

---

## PHASE 2: Service — Logique métier (50 min)

> **Prérequis:** TODO 1.1 et 1.2 doivent être faits (sinon les questions ne se lisent pas).

- [X] **TODO 2.1** — `QuizService.getAllQuestions()` (10 min)
  - Fichier : `src/main/java/com/kwiz/service/QuizService.java`
  - [X] Utiliser `questionRepository.findAllByOrderByOrderIndexAsc()`
  - [X] Retourner la liste

- [X] **TODO 2.2** — `QuizService.getQuestionById(Long id)` (10 min)
  - [X] Utiliser `questionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(...))`

- [X] **TODO 2.3** — `QuizService.isValidAnswer(Long questionId, String answer)` (15 min)
  - [X] Récupérer la question (via `getQuestionById`)
  - [X] Vérifier que `answer` est dans `question.getOptions()` (utiliser `.contains()`)
  - [X] Retourner `true` / `false`

- [X] **TODO 2.4** — `QuizService.isCorrectAnswer(Long questionId, String answer)` (10 min)
  - [X] Récupérer la question
  - [X] Comparer `question.getCorrectAnswer().equals(answer)`

- [X] **TODO 2.5** — `QuizService.createQuestion(Question question)` (5 min)
  - [X] Utiliser `questionRepository.save(question)` et retourner le résultat
  - ✅ Validation : `./mvnw.cmd test` → les 4 tests de `QuizServiceTests.java` doivent PASS

---

## PHASE 3: Controller — REST API (40 min)

> **Prérequis:** tous les TODOs 2.x doivent être faits.

- [X] **TODO 3.1** — `QuizController.getAllQuestions()` — `GET /api/questions` (10 min)
  - Fichier : `src/main/java/com/kwiz/controller/QuizController.java`
  - [X] Retourner `ResponseEntity.ok(quizService.getAllQuestions())`
  - Test : `curl http://localhost:8080/api/questions`

- [X] **TODO 3.2** — `QuizController.getQuestionById()` — `GET /api/questions/{id}` (10 min)
  - [X] Retourner `ResponseEntity.ok(quizService.getQuestionById(id))`
  - Test : `curl http://localhost:8080/api/questions/1`

- [X] **TODO 3.3** — `QuizController.createQuestion()` — `POST /api/questions` (10 min)
  - [X] Retourner `ResponseEntity.status(HttpStatus.CREATED).body(quizService.createQuestion(question))`

- [X] **TODO 3.4** — `QuizController.validateAnswer()` — `GET /api/questions/{id}/validate/{answer}` (15 min)
  - [X] Appeler `quizService.isValidAnswer()` → si faux, renvoyer 400
  - [X] Appeler `quizService.isCorrectAnswer()` → retourner `ResponseEntity.ok(Map.of("correct", isCorrect))`
  - Test : `curl http://localhost:8080/api/questions/1/validate/Paris`

---

## PHASE 4: Frontend React (1h)

> **Prérequis:** tous les TODOs 3.x doivent être faits.  
> Lancer le frontend dev : `cd kwiz-react-src/client && npm start` (port 3000)

- [X] **TODO 4.1** — `App.js` → `startGame(name)` (20 min)
  - Fichier : `kwiz-react-src/client/src/App.js`
  - [X] `setPlayerName(name)`
  - [X] `const res = await fetch("/api/questions")`
  - [X] `const data = await res.json()`
  - [X] Normaliser les options de chaque question avec `tryParseOptions(q.options)`
  - [X] `setQuestions(normalized)`
  - [X] `navigate("/questions")`
  - Test : cliquer "Démarrer" depuis http://localhost:3000 → doit afficher la première question

- [X] **TODO 4.2** — `questions.js` → `handleSelect(q, opt)` (5 min)
  - Fichier : `kwiz-react-src/client/src/components/questions.js`
  - [X] `setSelectedAnswers((prev) => ({ ...prev, [q.i]: opt }))`

- [X] **TODO 4.3** — `questions.js` → `handleSubmit()` (20 min)
  - [X] Parcourir toutes les questions avec `.reduce()`
  - [X] Comparer `selectedAnswers[q.i]` avec `q.correctAnswer`
  - [X] Appeler `onFinish(score)` avec le score final
  - Test : répondre à toutes les questions → doit afficher les résultats

---

## PHASE 5: Reconstruction du build React (5 min)

> Mettre à jour le fichier servi par Spring (localhost:8080) avec le nouveau code React.

```bash
cd kwiz-react-src/client
npm run build
# Puis copier build/ dans kwiz-spring/src/main/resources/static/
```

---

## PHASE 6: Sécurité (45 min)

> **Prérequis :** phases 1 à 5 terminées.  
> La dépendance `spring-boot-starter-security` est déjà ajoutée dans `pom.xml`.

- [X] **TODO 6.1** — `QuizController.java` : activer la validation des entrées (10 min)
  - Fichier : `src/main/java/com/kwiz/controller/QuizController.java`
  - [X] Importer `jakarta.validation.Valid`
  - [X] Ajouter `@Valid` devant `@RequestBody Question question` dans `createQuestion()`
  - Test : `curl -X POST http://localhost:8080/api/questions -H "Content-Type: application/json" -d '{}'`  
    → doit retourner **400** avec les champs manquants listés (géré par `GlobalExceptionHandler`)

- [X] **TODO 6.2** — `QuestionRepository.java` : requête JPQL paramétrée (10 min)
  - Fichier : `src/main/java/com/kwiz/repository/QuestionRepository.java`
  - [X] Importer `org.springframework.data.repository.query.Param`
  - [X] Écrire la méthode `searchByKeyword` avec `@Query` et `:keyword`
    ```java
    @Query("SELECT q FROM Question q WHERE LOWER(q.question) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Question> searchByKeyword(@Param("keyword") String keyword);
    ```
  - Pourquoi : un paramètre `:keyword` bindé par Hibernate est automatiquement échappé  
    → impossible d'injecter du SQL contrairement à une concaténation de String

- [X] **TODO 6.3** — `SecurityConfig.java` : configurer la chaîne de filtres HTTP (15 min)
  - Fichier : `src/main/java/com/kwiz/config/SecurityConfig.java` (squelette déjà créé)
  - [X] Implémenter `filterChain(HttpSecurity http)` :
    - Désactiver CSRF : `.csrf(csrf -> csrf.disable())`
    - Activer CORS : `.cors(Customizer.withDefaults())`
    - Session stateless : `.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))`
    - Règles d'accès :
      ```java
      .authorizeHttpRequests(auth -> auth
          .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
          .requestMatchers(HttpMethod.POST, "/api/questions").hasRole("ADMIN")
          .requestMatchers("/", "/index.html", "/static/**",
                           "/*.js", "/*.css", "/manifest.json", "/robots.txt", "/error").permitAll()
          .anyRequest().permitAll()
      )
      ```
    - Auth Basic : `.httpBasic(Customizer.withDefaults())`
    - Retourner `http.build()`
  - Test : `curl http://localhost:8080/api/questions` → **200** (GET public)

- [X] **TODO 6.4** — `SecurityConfig.java` : créer l'utilisateur admin en mémoire (5 min)
  - [X] Implémenter `userDetailsService()` :
    ```java
    UserDetails admin = User.builder()
        .username("admin")
        .password(passwordEncoder().encode("admin123"))
        .roles("ADMIN")
        .build();
    return new InMemoryUserDetailsManager(admin);
    ```
  - Test 1 : `curl -X POST http://localhost:8080/api/questions -d '{...}'` → **401** (sans auth)
  - Test 2 : `curl -u admin:admin123 -X POST http://localhost:8080/api/questions -H "Content-Type: application/json" -d '{"question":"Test?","options":["A","B"],"correctAnswer":"A","orderIndex":99}'` → **201**

- [X] **TODO 6.5** — `QuizController.java` : ajouter des logs dans `validateAnswer()` (5 min)
  - Fichier : `src/main/java/com/kwiz/controller/QuizController.java`
  - [X] Avant l'appel au service : `log.info("Validate answer for question {} : answer='{}'", id, answer)`
  - [X] Après l'appel : `log.info("Question {} → correct={}", id, isCorrect)`
  - Test : relancer le serveur, appeler `GET /api/questions/1/validate/Paris`  
    → les deux lignes doivent apparaître dans la console


---

## PHASE 7: Tests unitaires & d'intégration (1h)

> **Prérequis :** TODO 6.x terminés, `./mvnw.cmd test` doit déjà compiler.

- [ ] **TODO 7.1** — `QuizServiceTests.java` : 3 tests supplémentaires (30 min)
  - Fichier : `src/test/java/com/kwiz/service/QuizServiceTests.java`
  - [ ] **TODO 7.1a** — `testGetAllQuestions_ReturnsList()` (déjà déclaré, corps vide)
    - `when(questionRepository.findAllByOrderByOrderIndexAsc()).thenReturn(List.of(q1, q2))`
    - `assertEquals(2, result.size())`
    - `verify(questionRepository, times(1)).findAllByOrderByOrderIndexAsc()`
  - [ ] **TODO 7.1b** — `testIsValidAnswer_AnswerInOptions()` (déjà déclaré, corps vide)
    - Mock une question avec `options = List.of("Paris", "Lyon")`
    - `assertTrue(quizService.isValidAnswer(id, "Paris"))`
    - `assertFalse(quizService.isValidAnswer(id, "Berlin"))`
  - [ ] **TODO 7.1c** — `testIsValidAnswer_NullAnswer()` (déjà déclaré, corps vide)
    - `assertFalse(quizService.isValidAnswer(id, null))`
  - Test : `./mvnw.cmd test` → **7 tests PASS** dans `QuizServiceTests`

- [ ] **TODO 7.2** — `QuizControllerTests.java` : 3 tests MockMvc (25 min)
  - Fichier : `src/test/java/com/kwiz/controller/QuizControllerTests.java` (squelette déjà créé)
  - [ ] **TODO 7.2a** — `testGetAllQuestions_Returns200()`
    - `when(quizService.getAllQuestions()).thenReturn(List.of(q))`
    - `.andExpect(status().isOk())`
    - `.andExpect(jsonPath("$[0].question").value("Capitale ?"))`
  - [ ] **TODO 7.2b** — `testValidateAnswer_Correct()`
    - `when(quizService.isCorrectAnswer(1L, "Paris")).thenReturn(true)`
    - `.andExpect(jsonPath("$.correct").value(true))`
  - [ ] **TODO 7.2c** — `testValidateAnswer_Incorrect()`
    - `when(quizService.isCorrectAnswer(1L, "Lyon")).thenReturn(false)`
    - `.andExpect(jsonPath("$.correct").value(false))`
  - Test : `./mvnw.cmd test` → **3 tests PASS** dans `QuizControllerTests`

- [ ] **TODO 7.3** — CI local (5 min)
  - [ ] Lancer `./mvnw.cmd clean test`
  - [ ] Vérifier : **10 tests PASS**, 0 erreur

---


## PHASE 8: Parcours complet — de React à la BDD (1h30)

> **Objectif :** consolider l'ensemble de l'architecture en reliant chaque concept
> à son implémentation concrète dans ce projet.
> À la fin de cette phase tu dois pouvoir expliquer chaque couche et l'enchaînement
> d'un appel HTTP de bout en bout.

---

### 8.1 — Architecture MVC et couches Spring (20 min)

**Concept :** une requête HTTP traverse 4 couches dans l'ordre :
```
Client (React) → Controller → Service → Repository → BDD
```

- [ ] **Entités (Model)** — `Question.java`, `Player.java`, `Answer.java`
  - `@Entity` : mappe la classe sur une table SQL
  - `@Id` + `@GeneratedValue` : clé primaire auto-incrémentée
  - `@Convert(converter = JsonListConverter.class)` : sérialise `List<String>` en JSON dans une colonne TEXT
  - `@NotBlank` / `@NotEmpty` : contraintes de validation Bean Validation (activées par `@Valid` dans le controller)
  - **Question entretien :** *Quelle est la différence entre `@Entity` et `@Table` ?*
  Réponse : @Entity sert à créer une classe dans SpringBoot là ou @Table sert à transformer cette classe en table de donnée via les ORM

- [ ] **Repositories** — `QuestionRepository`, `PlayerRepository`, `AnswerRepository`
  - Étendent `JpaRepository<T, ID>` → CRUD gratuit (`save`, `findById`, `delete`, `count`, …)
  - Spring Data dérive les requêtes depuis le nom de la méthode : `findAllByOrderByOrderIndexAsc()`
  - `@Query("SELECT q FROM Question q WHERE … :keyword …")` → JPQL paramétrée (anti-injection)
  - **Question entretien :** *Pourquoi utiliser `:keyword` plutôt que de concaténer une String ?*
Réponse : :keyword sert à encapsuler la réponse de l'utilisateur et à l'insérer dans un chaine de caratère au lieu de directement exposer la BDD à l'input. Cela empèche les injections SQL

- [ ] **Services** — `QuizService`, `GameService`, `PlayerService`
  - `@Service` : bean Spring géré par le conteneur IoC
  - `@Transactional` : garantit qu'un ensemble d'opérations BDD est atomique (tout ou rien)
  - `@Transactional(readOnly = true)` : optimisation pour les requêtes de lecture (pas de flush)
  - **Question entretien :** *Que se passe-t-il si une méthode `@Transactional` lève une exception ?*
Réponse : 


- [ ] **Controllers** — `QuizController`, `GameController`
  - `@RestController` = `@Controller` + `@ResponseBody` (sérialise automatiquement en JSON)
  - `@RequestMapping("/api/questions")` : préfixe commun à tous les endpoints
  - `@GetMapping`, `@PostMapping`, `@PathVariable`, `@RequestBody`
  - `ResponseEntity<T>` : contrôle explicite du code HTTP retourné (200, 201, 400, 404, …)
  - `@Valid` sur `@RequestBody` : déclenche la validation Bean Validation avant d'entrer dans la méthode
  - **Question entretien :** *Quelle est la différence entre `@Controller` et `@RestController` ?*

---

### 8.2 — React : hooks et flux de données (20 min)

**Concept :** le frontend est une SPA (Single Page Application) qui gère son état local
avec des hooks et navigue sans rechargement de page.

- [ ] **`useState`** — état local du composant
  - `const [questions, setQuestions] = useState([])` → `questions` est la valeur, `setQuestions` la modifie
  - Tout appel à `setX(newValue)` déclenche un re-render du composant
  - `setSelectedAnswers(prev => ({ ...prev, [q.id]: opt }))` : mise à jour fonctionnelle pour éviter
    les problèmes de closure sur la valeur précédente
  - **Question entretien :** *Pourquoi utiliser la forme `prev => …` plutôt que `setX(x + 1)` ?*

- [ ] **`useEffect`** — effets de bord (fetch, timers, abonnements)
  - `useEffect(() => { fetch(…) }, [])` : s'exécute une fois après le premier render (dépendances vides)
  - `useEffect(() => { … }, [id])` : se ré-exécute chaque fois que `id` change
  - Retourner une fonction de nettoyage : `return () => socket.disconnect()`
  - **Question entretien :** *Quand utilise-t-on le tableau de dépendances vide `[]` ?*

- [ ] **`useContext`** — partager des données sans prop drilling
  - Créer un contexte : `const GameCtx = createContext(null)`
  - Fournir une valeur : `<GameCtx.Provider value={{ playerName, score }}>`
  - Consommer : `const { playerName } = useContext(GameCtx)`
  - Alternative à Redux pour des états globaux simples
  - **Question entretien :** *Quelle est la limite de `useContext` par rapport à Redux/Zustand ?*

---

### 8.3 — Temps réel avec Socket.io (10 min)

**Concept :** Socket.io ouvre une connexion persistante (WebSocket ou long-polling)
entre le client et le serveur, permettant des messages bidirectionnels en temps réel.

- [ ] **Côté serveur** — `kwiz-socket/server.js`
  - `io.on('connection', socket => { … })` : déclenché à chaque nouvelle connexion
  - `socket.emit('event', data)` : envoie un message à **ce** client uniquement
  - `io.emit('event', data)` : broadcast à **tous** les clients connectés
  - `socket.on('event', callback)` : écoute un message entrant

- [ ] **Côté client** — React
  - `const socket = io('http://localhost:3001')` : connexion au serveur Socket.io
  - Utiliser `useEffect` pour connecter/déconnecter proprement :
    ```js
    useEffect(() => {
      socket.on('newQuestion', setCurrentQuestion);
      return () => socket.off('newQuestion');   // nettoyage
    }, []);
    ```
  - **Question entretien :** *Pourquoi est-il important de faire un `socket.off()` dans le cleanup du `useEffect` ?*

---

### 8.4 — DTOs et sécurité des données exposées (15 min)

**Concept :** un DTO (Data Transfer Object) est une classe qui ne contient que les champs
à exposer à l'API, distinct de l'entité JPA. Il évite d'exposer des données sensibles.

- [ ] **Problème sans DTO**
  - L'entité `Question` expose `correctAnswer` directement dans `GET /api/questions`
  - Un joueur peut lire les réponses dans la réponse JSON et tricher

- [ ] **Solution avec DTO**
  - Créer `QuestionDTO.java` avec seulement `id`, `question`, `options`, `orderIndex` (sans `correctAnswer`)
  - Mapper dans le service : `new QuestionDTO(q.getId(), q.getQuestion(), q.getOptions(), q.getOrderIndex())`
  - Le controller retourne `List<QuestionDTO>` au lieu de `List<Question>`
  - La validation de la réponse reste sur l'endpoint `/validate/{answer}` côté serveur
  - **Exercice :** créer `QuestionDTO.java` et modifier `QuizService.getAllQuestions()` pour le retourner
  - **Question entretien :** *Quelle est la différence entre une entité et un DTO ? Pourquoi ne pas exposer directement l'entité ?*

---

### 8.5 — Tests : JUnit 5, Mockito, MockMVC (15 min)

**Concept :** les tests automatisés vérifient que le code se comporte comme attendu
sans toucher à la BDD ni démarrer un vrai serveur.

- [ ] **Tests unitaires (couche Service)** — `QuizServiceTests.java`
  - `@Mock QuestionRepository` : remplace le vrai repository par un objet contrôlé
  - `@InjectMocks QuizService` : injecte les mocks dans le service à tester
  - `when(repo.findById(1L)).thenReturn(Optional.of(q))` : configure le comportement du mock
  - `verify(repo, times(1)).findById(1L)` : vérifie qu'une méthode a bien été appelée
  - **Question entretien :** *Pourquoi utilise-t-on des mocks dans les tests unitaires ?*

- [ ] **Tests d'intégration (couche Controller)** — `QuizControllerTests.java`
  - `@WebMvcTest` : charge uniquement la couche Web (pas de BDD)
  - `MockMvc.perform(get("/api/questions"))` : simule un appel HTTP
  - `.andExpect(status().isOk())` : vérifie le code HTTP
  - `.andExpect(jsonPath("$[0].question").value("…"))` : vérifie le corps JSON
  - **Question entretien :** *Quelle est la différence entre `@WebMvcTest` et `@SpringBootTest` ?*

---

### 8.6 — `@Transactional` : cohérence des opérations (5 min)

- [ ] **Lecture** : `@Transactional(readOnly = true)` — interdit les écritures, optimise le flush Hibernate
- [ ] **Écriture** : `@Transactional` — si une exception runtime est levée, tout le bloc est rollback
- [ ] **Propagation** : par défaut `REQUIRED` — si une transaction existe déjà, la méthode la réutilise
- [ ] **Exemple concret** dans ce projet :
  - `QuizService.createQuestion()` est `@Transactional` → si le `save()` échoue, aucune donnée partielle n'est insérée
  - **Question entretien :** *Quel type d'exception déclenche un rollback automatique ?*

---

### 8.7 — Spring Security : sécuriser les endpoints par rôle (5 min)

- [ ] `SecurityFilterChain` : remplace l'ancienne `WebSecurityConfigurerAdapter` (dépréciée en Spring 5.7+)
- [ ] `csrf().disable()` : justifié uniquement pour les API REST stateless
- [ ] `SessionCreationPolicy.STATELESS` : aucun cookie de session, chaque requête porte ses credentials
- [ ] `.hasRole("ADMIN")` → Spring ajoute automatiquement le préfixe `ROLE_` en BDD
- [ ] `BCryptPasswordEncoder` : hachage irréversible (ne jamais stocker un mot de passe en clair)
- [ ] **Tester maintenant :**
  ```bash
  # Sans auth → 401
  curl -X POST http://localhost:8080/api/questions \
       -H "Content-Type: application/json" \
       -d '{"question":"Test?","options":["A","B"],"correctAnswer":"A","orderIndex":99}'

  # Avec auth ADMIN → 201
  curl -u admin:admin123 -X POST http://localhost:8080/api/questions \
       -H "Content-Type: application/json" \
       -d '{"question":"Test?","options":["A","B"],"correctAnswer":"A","orderIndex":99}'
  ```
- [ ] **Question entretien :** *Quelle est la différence entre authentication et authorization ?*

---

### ✅ Validation finale Phase 8

Être capable de répondre sans notes à ces questions :

1. Dans quel ordre une requête HTTP traverse-t-elle les couches de Spring Boot ?
2. Quelle annotation déclenche le rollback automatique d'une transaction ?
3. Pourquoi utilise-t-on un DTO plutôt qu'une entité dans la réponse API ?
4. Quelle est la différence entre `@Mock` et `@MockBean` ?
5. Pourquoi `useEffect` avec `[]` s'exécute-t-il une seule fois ?
6. Que fait `socket.off()` dans le return d'un `useEffect` ?
7. Quelle est la différence entre `csrf().disable()` (OK ici) et une app avec formulaires HTML (CSRF nécessaire) ?



- [ ] `GameService.getQuestionStats()` — compter les votes par option pour une question
- [ ] `GameService.hasAllPlayersAnswered()` — vérifier si tous les joueurs connectés ont répondu
- [ ] `GameService.getPlayerScore()` — ajouter un bonus basé sur `responseTimeMs`

---

## 🚀 Commandes utiles

```bash
# Lancer le backend (port 8080)
cd kwiz-spring
./mvnw.cmd spring-boot:run

# Lancer le frontend dev (port 3000)
cd kwiz-react-src/client
npm start

# Lancer les deux en même temps
cd kwiz-react-src/client
npm run dev

# Compiler + tester le backend
./mvnw.cmd clean test

# Reconstruire le frontend embarqué dans Spring
cd kwiz-react-src/client && npm run build
# Puis copier build/ vers kwiz-spring/src/main/resources/static/
```

---

## 🔧 Debug

**Problème: "Connection refused" sur MariaDB**
```bash
# Vérifier que le service MariaDB tourne (Windows)
net start | findstr MariaDB

# Vérifier que la DB existe
"C:\Program Files\MariaDB 12.3\bin\mysql.exe" -u root -p -e "SHOW DATABASES;"
```

**Problème: 500 sur GET /api/questions**
→ Vérifier que TODO 1.1 (`JsonListConverter`) est implémenté. Sinon Spring ne peut pas lire les options.

**Problème: Aucune question retournée (liste vide)**
→ Vérifier que TODO 1.2 (`DataInitializer`) est implémenté.

**Problème: Le frontend ne démarre pas après TODO 4.x**
→ La page sur localhost:8080 utilise l'ancien build. Pour voir vos changements React, utiliser `npm start` (port 3000) pendant le développement.

---

## 📚 Points clés à maîtriser pour l'entretien

**JPA/Hibernate**
- `@Entity`, `@Column`, `@GeneratedValue`
- Relations (`@OneToMany`, `@ManyToOne`)
- `@Transactional` et sessions
- `AttributeConverter` pour types custom (`JsonListConverter`)

**Spring Boot**
- `@Service`, `@Repository`, `@RestController`
- Injection de dépendances
- `CommandLineRunner` pour l'initialisation
- `ResponseEntity` et codes HTTP

**Sécurité**
- Valider côté serveur (jamais faire confiance au client)
- `GlobalExceptionHandler` → réponses d'erreur cohérentes
- Détection de triche (double réponse, réponse hors-options)

**Testing**
- JUnit 5 : `@Test`, `@DisplayName`
- Mockito : `@Mock`, `@InjectMocks`, `when(...).thenReturn(...)`
- Pattern AAA (Arrange, Act, Assert)
- `assertThrows` pour tester les exceptions

---

## 🎯 Ordre recommandé — 4h chrono

| Étape | Durée | Validation |
|---|---|---|
| TODO 1.1 — JsonListConverter | 20 min | serveur démarre sans erreur |
| TODO 1.2 — DataInitializer | 20 min | `GET /api/questions` → 5 questions |
| TODO 2.1 à 2.5 — QuizService | 50 min | `./mvnw.cmd test` → 4 tests PASS |
| TODO 3.1 à 3.4 — QuizController | 40 min | `curl /api/questions/1/validate/Paris` → `{"correct":false}` |
| TODO 4.1 à 4.3 — React | 60 min | jeu fonctionnel sur http://localhost:3000 |
| Phase 5 — rebuild | 5 min | jeu fonctionnel sur http://localhost:8080 |
| **Total** | **~3h15** | **+ 45 min de marge** |


## 💬 Questions d'entretien probables

> "Explique ta pile technique"
→ React frontend + Spring Boot backend + MariaDB + WebSocket temps réel

> "Comment tu gères les joueurs simultanés ?"
→ Transactions JPA + WebSocket broadcast + validation stricte

> "Qu'est-ce qu'une race condition ?"
→ 2 joueurs répondent à la même Q en même temps → vérifier avec @Transactional

> "Comment tu testerais cette API ?"
→ JUnit + Mockito pour les services + tests d'intégration pour les DB

---

**Bonne chance! 🚀**
