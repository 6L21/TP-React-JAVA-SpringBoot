# 📚 INDEX - Guide complet pour débuter

**Tu as créé un bac à sable Spring Boot pour ton entretien junior!**

Voici exactement par où commencer et dans quel ordre.

---

## 🎯 Par où commencer?

### Étape 1: Lis en premier (15 min)
```
1. Ce fichier (INDEX)
2. README.md (complet mais long)
3. QUICK_REFERENCE.md (10 concepts clés)
```

### Étape 2: Configure ton environnement (30 min)
```bash
# Télécharge et installe:
1. Java JDK 17+ (si pas)
   https://adoptium.net/

2. Maven 3.8+ (si pas)
   https://maven.apache.org/download.cgi

3. MariaDB (si pas)
   https://mariadb.org/download/

# Crée la DB:
mysql -u root -p
CREATE DATABASE kwiz_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Étape 3: Démarre l'appli (5 min)
```bash
cd kwiz-spring

# Configure ton password dans application.yml

mvn spring-boot:run
```

✅ Si tu vois "KWIZ Backend started on http://localhost:8080" → OK!

---

## 📖 ROADMAP d'apprentissage

### SEMAINE 1: Comprendre la structure (8-10h)

```
Jour 1-2:
├─ Lire: README.md + QUICK_REFERENCE.md
├─ Lancer: mvn spring-boot:run
└─ Tester: curl http://localhost:8080/api/questions

Jour 3-4:
├─ Lire: Architecture dans QUICK_REFERENCE.md#10
├─ Implémenter: TODOs 1.1 → 1.4 (Phase 1)
├─ Tests: curl + Postman (API_TESTING.md)
└─ Vérifier: Données dans MariaDB

Jour 5:
├─ Lire: QUICK_REFERENCE.md#2 + #3 (Service & Validation)
├─ Comprendre: Repository pattern
└─ Préparer: Questions pour ton mentor
```

### SEMAINE 2: WebSocket & Temps réel (8-10h)

```
Jour 1-2:
├─ Lire: QUICK_REFERENCE.md#5 + #8 (WebSocket)
├─ Implémenter: TODOs 2.1 → 2.3
├─ Tests: wscat -c ws://localhost:8080/ws
└─ Debug: Voir les messages en temps réel

Jour 3-4:
├─ Implémenter: TODOs 2.4 → 2.5
├─ Tests: 2 clients WebSocket simultanés
└─ Vérifier: Broadcast fonctionne

Jour 5:
├─ Adapter: Frontend React (FRONTEND_ADAPTATION.md)
├─ Intégrer: React + Spring Boot
└─ Tester: End-to-end du jeu
```

### SEMAINE 3: Sécurité & Tests (6-8h)

```
Jour 1-2:
├─ Lire: QUICK_REFERENCE.md#3 + #4 (Sécurité)
├─ Implémenter: TODOs 3.1 → 3.2
├─ Tester: Essayer de tricher (doit échouer!)
└─ Vérifier: 403 Forbidden retourné

Jour 3-4:
├─ Implémenter: TODOs 3.3 → 3.5
├─ Tests unitaires: mvn test (tous les tests PASS)
└─ Coverage: > 80%

Jour 5:
├─ Réviser: All 10 concepts
├─ Préparer: Demo pour l'entretien
└─ Notes: "Ce que j'ai appris"
```

### SEMAINE 4+: Bonus & Préparation (4-6h/semaine)

```
Optionnel (si temps):
├─ TODOs 4.1 → 4.5 (Features avancées)
├─ Leaderboard
├─ Pagination
└─ Rate limiting

Préparation entretien:
├─ Lire: ENTRETIEN_GUIDE.md
├─ Mémoriser: Réponses clés
├─ Présenter: Une démo live
└─ Pratiquer: Questions probables
```

---

## 📂 Structure des fichiers

```
kwiz-spring/
│
├─ 📖 DOCUMENTATION
│  ├─ README.md                    ← START HERE! Vue complète
│  ├─ QUICK_REFERENCE.md           ← 10 concepts clés
│  ├─ TRAINING_CHECKLIST.md        ← Checklist interactive
│  ├─ ENTRETIEN_GUIDE.md           ← Préparation entretien
│  ├─ TODOS_COMPLETE.md            ← Tous les TODOs détaillés
│  ├─ API_TESTING.md               ← Comment tester les endpoints
│  ├─ FRONTEND_ADAPTATION.md       ← Connecter React
│  └─ INDEX.md                     ← Ce fichier!
│
├─ 📝 CODE SOURCE
│  └─ src/main/java/com/kwiz/
│     ├─ KwizApplication.java
│     ├─ config/
│     │  ├─ WebSocketConfig.java   ← TODO 2.1
│     │  └─ CorsConfig.java        ← TODO 2.1
│     ├─ model/
│     │  ├─ Question.java          ← TODO 1.2
│     │  ├─ Player.java            ← TODO 1.3
│     │  ├─ Answer.java            ← TODO 1.4
│     │  └─ GameSession.java       ← TODO 2.3
│     ├─ repository/
│     │  ├─ QuestionRepository.java ← TODO 1.2
│     │  ├─ PlayerRepository.java   ← TODO 1.3
│     │  └─ AnswerRepository.java   ← TODO 1.4
│     ├─ service/
│     │  ├─ QuizService.java       ← TODO 1.2
│     │  ├─ PlayerService.java     ← TODO 1.3
│     │  └─ GameService.java       ← TODO 2.2
│     ├─ controller/
│     │  ├─ QuizController.java    ← TODO 1.2
│     │  ├─ GameController.java    ← TODO 3.3
│     │  └─ GameSocketHandler.java ← TODO 2.2
│     └─ exception/
│        ├─ GlobalExceptionHandler.java
│        ├─ ResourceNotFoundException.java
│        └─ CheatingAttemptException.java
│
├─ 🧪 TESTS
│  └─ src/test/java/com/kwiz/service/
│     └─ QuizServiceTests.java     ← TODO 3.5
│
├─ ⚙️ CONFIG
│  ├─ pom.xml                      ← Dépendances Maven
│  ├─ application.yml              ← Config MariaDB
│  ├─ data.sql                     ← Données de test
│  └─ .gitignore
```

---

## 🎯 Liens entre fichiers

```
LECTURE RECOMMANDÉE:
1. README.md (vue générale)
2. QUICK_REFERENCE.md (concepts clés)
3. TRAINING_CHECKLIST.md (plan d'action)
4. TODOS_COMPLETE.md (code détaillé)

QUAND TU CODES:
- Ouvre le fichier Java correspondant
- Cherche le TODO
- Lis le commentaire "Qu'on apprend"
- Implémente le TODO
- Teste avec API_TESTING.md

AVANT L'ENTRETIEN:
- Relis ENTRETIEN_GUIDE.md
- Relis QUICK_REFERENCE.md
- Prépare ta démo live
```

---

## ⏰ Temps estimé par phase

```
📊 PROGRESSION

Phase 1 (CRUD)        3-4h    ████████░░  [~20% du temps]
Phase 2 (WebSocket)   3-4h    ████████░░  [~20% du temps]
Phase 3 (Sécurité)    2-3h    ██████░░░░  [~15% du temps]
Phase 4 (Optionnel)   3-4h    ████░░░░░░  [~15% du temps]
Révision & Entretien  3-4h    ████░░░░░░  [~15% du temps]
                     ─────
TOTAL MINIMUM        8-10h    ██████░░░░  [Junior minimal]
TOTAL RECOMMANDÉ    15-16h    ███████░░░░  [Junior complet]
```

---

## ✅ Checklist avant de démarrer

- [ ] Java 17+ installé (`java -version`)
- [ ] Maven 3.8+ installé (`mvn -version`)
- [ ] MariaDB en cours (`mysql -u root -p`)
- [ ] Base `kwiz_db` créée
- [ ] `mvn spring-boot:run` démarre sans erreur
- [ ] `curl http://localhost:8080/api/questions` retourne `[]`
- [ ] Tu as lu README.md
- [ ] Tu as imprimé QUICK_REFERENCE.md

---

## 🚀 Premier test en 5 minutes

```bash
# 1. Lancer le serveur
cd kwiz-spring
mvn spring-boot:run

# 2. En parallèle, dans un autre terminal:
# Récupérer les questions
curl http://localhost:8080/api/questions
# Doit retourner: [] (array vide)

# 3. Créer une question
curl -X POST http://localhost:8080/api/questions \
  -H "Content-Type: application/json" \
  -d '{
    "question":"Quel est la capitale de la France?",
    "options":"[\"Paris\",\"Berlin\",\"Rome\"]",
    "correctAnswer":"Paris",
    "orderIndex":1
  }'
# Doit retourner la question avec "id": 1

# 4. Créer un joueur
curl -X POST http://localhost:8080/api/game/players \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","sessionId":"s123"}'
# Doit retourner le joueur

✅ Si tout marche → Tu es bon pour démarrer!
```

---

## 💬 Questions fréquentes

**Q: Par où commencer exactement?**
A: 
1. Relis ce fichier (INDEX)
2. Lis README.md
3. Fais le "Premier test en 5 minutes"
4. Commence TODO 1.1

**Q: J'ai du temps pour combien de TODOs?**
A: 
- 10h? → Priorité TODOs 1.1-1.4, 2.1-2.2, 3.1, 3.5
- 15h? → Tous les TODOs Phase 1-3
- 20h+? → Ajouter Phase 4

**Q: Je dois faire les tests?**
A: Oui! TODO 3.5 est critique. `mvn test` doit passer.

**Q: Je dois adapter React?**
A: Non obligatoire. Mais recommandé pour comprendre l'intégration.

**Q: Je peux juste lire le code?**
A: Non! L'entretien va te demander d'expliquer ET d'implémenter.

---

## 🆘 Besoin d'aide?

```
Problème: Erreur Maven
Solution: mvn clean install

Problème: MariaDB ne démarre pas
Solution: /usr/local/mysql/bin/mysql.server start

Problème: Port 8080 occupé
Solution: lsof -i :8080 && kill -9 PID

Problème: Pas de questions dans /api/questions
Solution: Vérifier data.sql, relancer avec mvn spring-boot:run
```

---

## 📚 Ressources externes

```
Official Docs:
- Spring Boot: https://spring.io/guides/gs/spring-boot/
- JPA: https://www.baeldung.com/jpa-hibernate-difference
- WebSocket: https://www.baeldung.com/spring-websockets

Tutoriels YouTube:
- Spring Boot in 100 Steps
- JPA/Hibernate Basics
- Testing with JUnit 5 and Mockito

Communauté:
- Stack Overflow tag:spring-boot
- Reddit r/java
- Spring Community Discord
```

---

## 🎓 À retenir

```
✅ À faire:
   - Implémenter TOUS les TODOs
   - Tester chaque TODO
   - Écrire des tests unitaires
   - Préparer tes explications
   - Faire une démo live

❌ À ÉVITER:
   - Faire confiance au client
   - Ne pas valider les inputs
   - Ignorer les tests
   - Répondre "j'sais pas" en entretien
   - Coder sans comprendre pourquoi
```

---

## 🎯 Objectif final

Quand l'entretien te demande:
> "Comment tu optimiserais ton architecture pour 100k utilisateurs?"

Tu dois pouvoir dire:
> "Je cacherais les questions en Redis, j'utiliserais un message broker 
> comme RabbitMQ pour la synchronisation distribuée, et je scalerait 
> horizontalement avec un load balancer. Voici mon code qui montre 
> les foundations..."

---

**C'est le moment de coder! Bonne chance! 🚀**

Commence par:
```bash
cd kwiz-spring
cat README.md
```
