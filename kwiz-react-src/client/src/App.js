import "./App.css";
import QuestionsComponent from "./components/questions";
import HomeComponent from "./components/home";
import ResultsComponent from "./components/results";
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

  const startGame = async (name) => {
    setPlayerName(name);
    try {
      const res = await fetch("/api/questions");
      const data = await res.json();
      const normalized = data.map((q) => ({ ...q, options: tryParseOptions(q.options) }));
      setQuestions(normalized);
      navigate("/questions");
    } catch (e) {
      console.error("Failed to load questions:", e);
      alert("Impossible de charger les questions");
    }
  };

  const finishGame = (calculatedScore) => {
    setScore(calculatedScore);
    navigate("/results");
  };

  // TODO: FEAT-SCORE-7 - Ajouter une fonction pour sauvegarder le score dans le backend
  // Consigne:
  // 1. Créer une fonction async saveScore(name, score)
  // 2. Utiliser fetch avec la méthode PUT vers /api/players/{name}/score?score={score}
  // 3. Gérer les erreurs avec try/catch
  // 4. Appeler cette fonction dans finishGame après avoir mis à jour le score
  // Indice: Utiliser encodeURIComponent(name) pour gérer les noms avec espaces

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
