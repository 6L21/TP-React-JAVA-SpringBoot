# 🔗 Adapter le Frontend React au Backend Spring Boot

Modifications simples du frontend existant pour le connecter à Spring Boot.

---

## 📝 Fichiers à modifier

### 1. `App.js` - Changer le ENDPOINT

**AVANT (Node.js):**
```javascript
const ENDPOINT = "http://localhost:8080";
const socket = openSocket(ENDPOINT, { transports: ["websocket"] });
```

**APRÈS (Spring Boot STOMP):**
```javascript
import SockJS from 'sockjs-client';
import Stomp from 'stompjs';

// Socket.io ne marche pas directement → STOMP WebSocket
const socket = Stomp.over(new SockJS('http://localhost:8080/ws'));

// Alternative: Garder Socket.io mais faire un bridge
// const socket = openSocket("http://localhost:8080");
```

---

### 2. `home.js` - Adapter les messages

**AVANT:**
```javascript
socket.on(messages.CLIENT_NAMES_MESSAGE, (clients_names) => {
    // Traiter clients_names
});

socket.emit(messages.CLIENT_JOIN_MESSAGE, playerName);
```

**APRÈS (avec STOMP):**
```javascript
// S'abonner aux mises à jour
socket.subscribe('/topic/players-list', (message) => {
    const data = JSON.parse(message.body);
    // Traiter les joueurs
    setClients(data.players);
});

// Envoyer un message
socket.send('/app/game/join', {}, JSON.stringify({
    name: playerName
}));
```

---

### 3. `questions.js` - Adapter les réponses

**AVANT:**
```javascript
socket.emit(messages.CLIENT_ANSWERS_MESSAGE, {
    questionID: q.id,
    answer: opt,
});

socket.on(messages.CLIENT_ANSWERS_MESSAGE, (stats) => {
    setAnswersStats(stats);
});
```

**APRÈS (avec STOMP):**
```javascript
// Envoyer la réponse
socket.send('/app/game/answer', {}, JSON.stringify({
    playerSessionId: socket.id, // ou récupérer d'une source
    questionId: q.id,
    playerAnswer: opt
}));

// Recevoir les stats
socket.subscribe('/topic/answers', (message) => {
    const stats = JSON.parse(message.body);
    setAnswersStats(stats);
});
```

---

### 4. `package.json` - Ajouter les dépendances

```json
{
  "dependencies": {
    "react": "^18.2.0",
    "react-router-dom": "^7.10.1",
    "bootstrap": "^5.3.2",
    "socket.io-client": "^4.7.2",
    "sockjs-client": "^1.6.1",  // ← NOUVEAU
    "stompjs": "^2.3.3"           // ← NOUVEAU
  }
}
```

**Installer:**
```bash
npm install sockjs-client stompjs
```

---

### 5. API REST au lieu de WebSocket (optionnel)

**Récupérer les questions via REST:**
```javascript
useEffect(() => {
    fetch("http://localhost:8080/api/questions")
        .then(r => r.json())
        .then(questions => setQuestions(questions));
}, []);
```

**Soumettre une réponse via REST + WebSocket:**
```javascript
// Option 1: REST (synchrone)
async function submitAnswer(questionId, answer) {
    const response = await fetch('http://localhost:8080/api/game/answer', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({
            playerSessionId: socket.id,
            questionId,
            playerAnswer: answer
        })
    });
    return response.json();
}

// Option 2: WebSocket (asynchrone, temps réel)
function submitAnswer(questionId, answer) {
    socket.send('/app/game/answer', {}, JSON.stringify({
        playerSessionId: socket.id,
        questionId,
        playerAnswer: answer
    }));
}
```

---

## 🎯 Architecture finale

```
Frontend React (localhost:3000)
    │
    ├─ HTTP (REST): GET /api/questions, GET /api/leaderboard
    │
    └─ WebSocket (STOMP):
       ├─ /ws connection
       ├─ /app/game/join (envoyer)
       ├─ /topic/players-list (recevoir)
       ├─ /app/game/answer (envoyer)
       ├─ /topic/answers (recevoir)
       └─ /topic/game-start (recevoir)

Backend Spring Boot (localhost:8080)
    │
    ├─ REST Controller: /api/...
    ├─ WebSocket Handler: @MessageMapping
    ├─ Services: Logique métier
    ├─ Repositories: JPA queries
    └─ MariaDB
```

---

## 🧪 Test complet

```bash
# Terminal 1: Spring Boot
cd kwiz-spring
mvn spring-boot:run

# Terminal 2: React
cd client
npm start
# Ouvre http://localhost:3000

# Terminal 3: Wscat pour debug
wscat -c ws://localhost:8080/ws
```

**Dans le navigateur:**
1. Entrez votre pseudo
2. Cliquez "Modifier le pseudo"
3. Cliquez "Lancer la partie"
4. Répondez aux questions
5. Les réponses doivent s'afficher en temps réel

---

## 🚀 Migration progressive

**Jour 1:** REST seulement
- GET /api/questions
- POST /api/game/answer (poll des résultats)

**Jour 2:** WebSocket pour les mises à jour
- /topic/answers en temps réel
- Les votes s'affichent au fur et à mesure

**Jour 3:** Full Stack
- Architecture complète
- Tests end-to-end

---

**Bon développement! 🎉**
