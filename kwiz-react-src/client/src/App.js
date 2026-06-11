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
    // TODO 4.1 — Démarrer une partie : charger les questions depuis l'API et naviguer
    //
    // Étapes :
    //   1. Stocker le nom du joueur avec setPlayerName(name || "Player")
    //   2. Faire un fetch("/api/questions") et récupérer le JSON (await res.json())
    //   3. Normaliser les options : data.map((q) => ({ ...q, options: tryParseOptions(q.options) }))
    //   4. Stocker les questions avec setQuestions(normalized)
    //   5. Naviguer vers "/questions" avec navigate("/questions")
    //   6. Entourer d'un try/catch : en cas d'erreur, console.error + alert("Impossible de charger les questions")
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
