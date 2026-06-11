# 🧪 API Testing Guide - Postman / cURL

## 📊 Avant de commencer

1. Lancer l'application: `mvn spring-boot:run`
2. Vérifier que c'est up: `curl http://localhost:8080/api/questions`

---

## 🔴 PHASE 1: Questions & Players

### 1.2.1 - Récupérer toutes les questions
```bash
# cURL
curl http://localhost:8080/api/questions

# Postman
GET http://localhost:8080/api/questions
```

**Réponse attendue** (200 OK):
```json
[
  {
    "id": 1,
    "question": "What is the capital of France?",
    "options": "[\"Paris\", \"London\", \"Berlin\"]",
    "correctAnswer": "Paris",
    "orderIndex": 1
  }
]
```

---

### 1.2.2 - Créer une nouvelle question (ADMIN)
```bash
curl -X POST http://localhost:8080/api/questions \
  -H "Content-Type: application/json" \
  -d '{
    "question": "Quelle est la plus grande mer?",
    "options": "[\"Méditerranée\", \"Baltique\", \"Noire\"]",
    "correctAnswer": "Méditerranée",
    "orderIndex": 6
  }'
```

**Réponse attendue** (201 Created):
```json
{
  "id": 6,
  "question": "Quelle est la plus grande mer?",
  ...
}
```

---

### 1.3.1 - Créer un joueur
```bash
curl -X POST http://localhost:8080/api/game/players \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice",
    "sessionId": "socket_123abc"
  }'
```

**Réponse attendue** (201 Created):
```json
{
  "id": 1,
  "name": "Alice",
  "sessionId": "socket_123abc",
  "isConnected": true,
  "createdAt": "2024-06-01T10:30:00",
  "lastActivityAt": "2024-06-01T10:30:00"
}
```

---

### 1.3.2 - Récupérer tous les joueurs connectés
```bash
curl http://localhost:8080/api/game/players
```

**Réponse attendue** (200 OK):
```json
[
  {
    "id": 1,
    "name": "Alice",
    "isConnected": true
  },
  {
    "id": 2,
    "name": "Bob",
    "isConnected": true
  }
]
```

---

### 1.3.3 - Compter les joueurs connectés
```bash
curl http://localhost:8080/api/game/players/count
```

**Réponse attendue** (200 OK):
```json
{
  "connectedPlayers": 2
}
```

---

## 🟡 PHASE 2: WebSocket (Temps réel)

### 2.1.1 - Se connecter au WebSocket
```bash
# Installer wscat: npm install -g wscat
wscat -c ws://localhost:8080/ws
```

Vous devriez voir:
```
Connected (press CTRL+C to quit)
>
```

---

### 2.2.1 - Rejoindre la partie
```json
// Envoyer:
SUBSCRIBE
id:0
destination:/topic/players-list

MESSAGE
id:1
destination:/app/game/join
content-length:20

{"name":"Alice"}
```

**Réponse attendue** (tous les clients reçoivent):
```json
{
  "status": "player_joined",
  "message": "New player: Alice"
}
```

---

### 2.2.2 - Soumettre une réponse
```json
// D'abord s'abonner:
SUBSCRIBE
id:1
destination:/topic/answers

// Puis envoyer une réponse:
MESSAGE
id:2
destination:/app/game/answer
content-length:100

{
  "playerSessionId": "socket_123abc",
  "questionId": 1,
  "playerAnswer": "Paris"
}
```

**Réponse attendue** (broadcast à tous):
```json
{
  "status": "answer_received",
  "questionId": 1,
  "isCorrect": true
}
```

---

## 🟢 PHASE 3: Sécurité & Validation

### 3.1.1 - Envoyer une réponse INVALIDE (doit échouer!)
```bash
curl -X POST http://localhost:8080/api/game/answer \
  -H "Content-Type: application/json" \
  -d '{
    "playerSessionId": "socket_123abc",
    "questionId": 1,
    "playerAnswer": "INVALID_ANSWER_NOT_IN_OPTIONS"
  }'
```

**Réponse attendue** (400 Bad Request):
```json
{
  "status": "forbidden",
  "message": "Invalid answer provided. Not in the options list."
}
```

---

### 3.1.2 - Répondre 2x à la même question (doit échouer!)
```bash
# 1ère réponse: ✅ Acceptée
curl -X POST http://localhost:8080/api/game/answer \
  -H "Content-Type: application/json" \
  -d '{
    "playerSessionId": "socket_123abc",
    "questionId": 1,
    "playerAnswer": "Paris"
  }'

# 2e réponse à la même Q: ❌ Doit échouer!
curl -X POST http://localhost:8080/api/game/answer \
  -H "Content-Type: application/json" \
  -d '{
    "playerSessionId": "socket_123abc",
    "questionId": 1,
    "playerAnswer": "Berlin"
  }'
```

**Réponse attendue** (403 Forbidden):
```json
{
  "status": "forbidden",
  "message": "You have already answered this question!"
}
```

---

## 🟢 PHASE 4: Stats & Leaderboard

### 4.2.1 - Récupérer le leaderboard
```bash
curl http://localhost:8080/api/game/leaderboard
```

**Réponse attendue** (200 OK):
```json
[
  {
    "playerName": "Alice",
    "score": {
      "playerId": 1,
      "correctAnswers": 5
    }
  },
  {
    "playerName": "Bob",
    "score": {
      "playerId": 2,
      "correctAnswers": 3
    }
  }
]
```

---

### 4.3.1 - Récupérer les questions avec pagination
```bash
# Page 1 (0-indexed)
curl "http://localhost:8080/api/questions?page=0&size=10"

# Page 2
curl "http://localhost:8080/api/questions?page=1&size=10"
```

---

## 🧪 Scénario complet de test

```bash
# === SETUP ===

# 1. Créer 2 joueurs
curl -X POST http://localhost:8080/api/game/players \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","sessionId":"s1"}'

curl -X POST http://localhost:8080/api/game/players \
  -H "Content-Type: application/json" \
  -d '{"name":"Bob","sessionId":"s2"}'

# 2. Vérifier qu'on a 2 joueurs
curl http://localhost:8080/api/game/players/count

# === JEUX ===

# 3. Récupérer les questions
curl http://localhost:8080/api/questions

# 4. Alice répond (WebSocket)
# ... (voir exemple 2.2.2)

# 5. Bob répond (WebSocket)
# ... (voir exemple 2.2.2)

# 6. Vérifier les stats
curl "http://localhost:8080/api/game/questions/1/stats"

# 7. Voir le leaderboard
curl http://localhost:8080/api/game/leaderboard

# === FIN ===
```

---

## 📊 Collection Postman

Tu peux créer une collection dans Postman avec tous ces endpoints:

```json
{
  "info": {
    "name": "KWIZ API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Questions",
      "item": [
        {"name": "GET all", "request": {"method": "GET", "url": "{{base_url}}/questions"}},
        {"name": "POST create", "request": {"method": "POST", "url": "{{base_url}}/questions"}}
      ]
    },
    {
      "name": "Players",
      "item": [
        {"name": "GET all", "request": {"method": "GET", "url": "{{base_url}}/game/players"}},
        {"name": "POST create", "request": {"method": "POST", "url": "{{base_url}}/game/players"}}
      ]
    }
  ],
  "variable": [
    {"key": "base_url", "value": "http://localhost:8080/api"}
  ]
}
```

---

## 🐛 Debug

### Voir les logs
```bash
mvn spring-boot:run -X
# ou dans application.yml: logging.level.com.kwiz: DEBUG
```

### Vérifier la BDD
```bash
mysql -u root -p kwiz_db
SELECT * FROM questions;
SELECT * FROM players;
SELECT * FROM answers;
```

### Vérifier WebSocket
```bash
# Installer wscat
npm install -g wscat

# Se connecter
wscat -c ws://localhost:8080/ws

# Voir les messages en temps réel
```

---

**Bonne chance avec les tests! 🚀**
