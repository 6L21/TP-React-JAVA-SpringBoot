# KWIZ Spring Boot - Assistant d'entraînement

## 🎓 Comment utiliser ce projet pour l'entretien

### Étape 1: Comprendre la structure
```bash
cd kwiz-spring
cat README.md
# Lire les TODOs commentés dans chaque fichier
```

### Étape 2: Implémenter les TODOs par phase
- **Phase 1** (1-2h): Entités + CRUD
- **Phase 2** (2-3h): WebSocket + temps réel
- **Phase 3** (2-3h): Sécurité + tests
- **Phase 4** (3-4h): Features optionnelles

### Étape 3: Préparer tes explications
Chaque TODO a un concept clé à expliquer en entretien.

---

## 📝 TODOs prioritaires pour un junior

```
🔴 ESSENTIELS (comprendre):
1.1 → Setup Spring Boot + MariaDB
1.2 → Entités JPA + Repositories
2.1 → Configuration WebSocket
3.1 → Validation côté serveur
3.5 → Tests unitaires

🟡 IMPORTANT (maîtriser):
1.3 → @Service pattern
1.4 → Relationships JPA
2.2 → Message broadcasting
3.2 → Exception handling

🟢 BONUS (si temps):
4.1 → Calculs complexes
4.2 → Leaderboard
4.5 → Rate limiting
```

---

## 🎯 Réponses clés à préparer

Pour chaque TODO, tu dois pouvoir expliquer:

**TODO 1.2 - Entités JPA**
```
Q: "Pourquoi utiliser JPA plutôt que requêtes SQL?"
A: Type safety + ORM automatique + relationships + lazy loading
   Exemples: @OneToMany automatise les JOINs
```

**TODO 2.1 - WebSocket**
```
Q: "Pourquoi STOMP au lieu de Socket.io?"
A: Natif Spring + plus simple + fallback HTTP
   Socket.io c'est mieux si déjà en Node.js
```

**TODO 3.1 - Validation**
```
Q: "Pourquoi valider côté serveur si on a du front?"
A: Le client c'est du territoire ennemi!
   Quelqu'un peut modifier le JavaScript
   Serveur = source de vérité
```

**TODO 3.5 - Tests**
```
Q: "Quand est-ce qu'on test?"
A: Après implémenter une logique métier
   Mocking les dépendances externes
   AAA pattern: Arrange, Act, Assert
```

---

## ⏱️ Planning d'entraînement (selon ton temps)

### Option 1: 2 semaines (15h)
- Semaine 1 (8h): Phase 1 + Phase 2
- Semaine 2 (7h): Phase 3 + révision

### Option 2: 3 semaines (12h)
- Semaine 1 (4h): Phase 1 uniquement
- Semaine 2 (4h): Phase 2
- Semaine 3 (4h): Phase 3 + préparer explications

### Option 3: 1 semaine crash (10h)
- Focus sur les TODOs ESSENTIELS seulement
- Sauter Phase 4
- Préparer les 3-4 explications clés

---

## 🚨 Checklist avant l'entretien

- [ ] J'ai compris JPA/Spring Boot basics
- [ ] Je peux expliquer WebSocket vs Socket.io
- [ ] Je peux énumérer 3 failles de sécurité que j'ai trouvées
- [ ] J'ai au moins 4 tests unitaires qui passent
- [ ] Je peux dessiner l'architecture sur un papier
- [ ] Je peux expliquer comment gère-t-on les race conditions
- [ ] Je peux montrer que le jeu fonctionne (video/screenshot)
- [ ] J'ai une liste de 10 questions probables + mes réponses

---

## 💡 Astuces pour briller en entretien

**1. Montre ton code, pas seulement ta connaissance**
```
❌ "Je connais Spring Boot"
✅ "Regardez, dans QuizService j'utilise @Transactional 
    pour éviter les race conditions..."
```

**2. Explique tes choix architecturaux**
```
❌ "J'ai utilisé JPA"
✅ "J'ai choisi JPA plutôt que SQL raw parce que:
    - Type safety (évite les erreurs)
    - Relationships automatiques
    - Migrations faciles plus tard"
```

**3. Montre ta conscience de la sécurité**
```
❌ "Je fais de la validation"
✅ "J'ai trouvé une faille: quelqu'un pouvait envoyer 
    une réponse invalide directement au serveur.
    Je l'ai fixée en validant TOUJOURS côté serveur,
    jamais faire confiance au client."
```

**4. Pose des questions**
```
"Vous utilisez Spring Boot en production?"
"Comment vous gérez les 10k+ utilisateurs simultanés?"
"Vous avez un message broker ou juste in-memory?"
```

---

## 📚 Ressources pour apprendre

```
JPA Basics:
https://www.baeldung.com/jpa-hibernate-difference

Spring Web MVC:
https://docs.spring.io/spring-framework/reference/web/webmvc.html

WebSocket STOMP:
https://docs.spring.io/spring-framework/reference/web/websocket.html

Testing:
https://www.baeldung.com/spring-boot-testing
```

---

## 🎮 Exercices pratiques

### Exercice 1: Ajouter une colonne à Question
- Ajouter `difficulty` (EASY, MEDIUM, HARD)
- Créer la migration
- Vérifier que ça marche

### Exercice 2: Créer un nouvel endpoint
- GET /api/game/my-score/{playerId}
- Retourner le score du joueur
- Tester

### Exercice 3: Implémenter une règle métier
- Les réponses rapides (< 5 sec) donnent +2 points
- Les réponses lentes (> 30 sec) donnent 0 points
- Ajouter le calcul dans getPlayerScore

### Exercice 4: Détecter une triche
- Un joueur essaie de répondre à une Q qui n'existe pas
- Le serveur doit rejeter avec un 400
- Vérifier que c'est loggé comme "suspicious"

---

**Tu es prêt! Bonne chance pour l'entretien! 🚀**
