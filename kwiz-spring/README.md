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
| TODO ID | Couche | Fichier | Action | Statut |
| --- | --- | --- | --- | --- |
| FEAT-SCORE-2 | 🗄️ MariaDB | BDD | ALTER TABLE players ADD COLUMN score INT DEFAULT 0; | ⏳ Pending |
| FEAT-SCORE-3 | 🏗️ Model | Player.java | Ajouter champ score | ⏳ Pending |
| FEAT-SCORE-4 | 📥 Repository | PlayerRepository.java | Ajouter findByName | ⏳ Pending |
| FEAT-SCORE-5 | 🎭 Service | PlayerService.java | Créer le service | ⏳ Pending |
| FEAT-SCORE-6 | 🎛️ Controller | PlayerController.java | Créer le contrôleur | ⏳ Pending |
| FEAT-SCORE-7 | 🎨 Frontend | App.js | Passer playerName + ajouter saveScore | ⏳ Pending |
| FEAT-SCORE-8 | 🎨 Frontend | results.jsx | Sauvegarder le score via fetch | ⏳ Pending |