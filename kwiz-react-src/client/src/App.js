import "./App.css";
import QuestionsComponent from "./components/questions";
import HomeComponent from "./components/home";
import ResultsComponent from "./components/results";
import LeaderboardComponent from "./components/leaderboard";
import HistoryComponent from "./components/history";
import { Routes, Route, useNavigate } from "react-router-dom";
import React, { useState } from "react";

import "bootstrap/dist/css/bootstrap.css";
/*
IMPORTANT : Renommer les clients pour profiter des gif de fin de partie
*/

function App() {
  const [questions, setQuestions] = useState([]);
  const [playerName, setPlayerName] = useState("");
  const [score, setScore] = useState(null);
  const navigate = useNavigate();

  const startGame = async (name, category) => {
    setPlayerName(name);
    try {
      // TODO (Level 2): Construire l'URL `/api/questions` en ajoutant
      // le paramètre de requête `?category=` lorsque `category` est fourni.
      // Utiliser `encodeURIComponent(category)` pour encoder la valeur.
      // Pour l'exercice, appeler simplement `/api/questions` (retourne toutes
      // les questions) afin de garder le comportement sûr.
      const url = "/api/questions";
      const res = await fetch(url);
      const data = await res.json();
      const normalized = data.map((q) => ({ ...q, options: tryParseOptions(q.options) }));
      setQuestions(normalized);
      navigate("/questions");
    } catch (e) {
      console.error("Failed to load questions:", e);
      alert("Impossible de charger les questions");
    }
  };

  const finishGame = async (calculatedScore, selectedAnswers) => {
    setScore(calculatedScore);
    // TODO: Construire et envoyer au backend le batch des réponses de la session en fin de partie.

    navigate("/results");
  };

  // Fonction utilitaire: sauvegarder le score dans le backend

const saveScore = async (name, score) => {
  try {
    const response = await fetch('/api/players/' + encodeURIComponent(name) + '/score?score=' + score, {
      method: 'PUT',
    });
    if (!response.ok) {
      throw new Error('Failed to save score');
    }
  } catch (e) {
    console.error("Failed to save score:", e);
    alert("Impossible de sauvegarder le score");
  }
};

  return (
    <div className="App h-100">
      <div className="container">
        <div className="row">
          <div className=" col header">
            <h1 className="display-1 fw-bold">Kwizzz</h1>
            <p className="display-5"> Interactive Single-Client Quizz.</p>
          </div>
        </div>
      </div>

      <Routes>
        <Route
          exact
          path="/"
          element={<HomeComponent onStart={startGame} />}
        />
        <Route
          path="/questions"
          element={<QuestionsComponent questions={questions} onFinish={finishGame} />}
        />
        <Route
          path="/results"
          element={<ResultsComponent playerName={playerName} score={score} />}
        />
        <Route
          path="/leaderboard"
          element={
            <div className="container p-2">
              {/* TODO (Level 1): Enregistrer la route `/leaderboard` pour rendre le
                  composant `LeaderboardComponent`.
                  Exemple d'implémentation :
                    <Route path="/leaderboard" element={<LeaderboardComponent />} />
                  Remplacez ce placeholder par le rendu réel du composant pour
                  activer la route. */}
            </div>
          }
        />
        <Route path="/history" element={<HistoryComponent />} />
      </Routes>

      <div className="container-fluid">
        <div className="row">
          <footer id="site-footer">
            <p>Copyright &copy;KWIZZZ 2022</p>
          </footer>
        </div>
      </div>
    </div>
  );
}

function tryParseOptions(options) {
  if (Array.isArray(options)) return options;
  if (!options) return [];
  try {
    // options may be stored as JSON string or as a quoted JSON string
    const parsed = JSON.parse(options);
    if (Array.isArray(parsed)) return parsed;
    // some entries are double-quoted strings, try to strip
    if (typeof parsed === "string") return JSON.parse(parsed);
  } catch (e) {
    // fallback: try to strip extra quotes
    try {
      return JSON.parse(options.replace(/^\\"|\\"$/g, ""));
    } catch (e2) {
      return [];
    }
  }
  return [];
}

export default App;
