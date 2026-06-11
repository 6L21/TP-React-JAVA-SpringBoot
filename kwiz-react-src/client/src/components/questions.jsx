import { useState } from "react";
import { useNavigate } from "react-router-dom";

function QuestionsComponent(props) {
  const { questions, onFinish } = props;
  const [selectedAnswers, setSelectedAnswers] = useState({});
  const navigate = useNavigate();

  function parseOptions(options) {
    if (Array.isArray(options)) return options;
    if (!options) return [];
    try {
      // attempt to parse once
      const parsed = JSON.parse(options);
      if (Array.isArray(parsed)) return parsed;
      // if parsing yields a string (double-encoded), parse again
      if (typeof parsed === "string") {
        try {
          const twice = JSON.parse(parsed);
          if (Array.isArray(twice)) return twice;
        } catch (e) {
          // ignore
        }
      }
    } catch (e) {
      // fallback: try to strip surrounding quotes and parse
      try {
        const stripped = options.replace(/^"|"$/g, "");
        const p = JSON.parse(stripped);
        if (Array.isArray(p)) return p;
      } catch (e2) {
        // give up
      }
    }
    return [];
  }

  const handleSelect = (q, opt) => {
    // TODO 4.2 — Enregistrer la réponse sélectionnée pour une question
    //
    // selectedAnswers est un objet { [id_question]: "réponse_choisie" }
    // Mettre à jour l'état en conservant les réponses déjà sélectionnées :
    //   setSelectedAnswers((prev) => ({ ...prev, [q.id]: opt }));
    setSelectedAnswers((prev) => ({ ...prev, [q.id]: opt }));
  };

  const handleSubmit = () => {
    // TODO 4.3 — Calculer le score et terminer la partie
    //
    // Étapes :
    //   1. Initialiser un compteur score = 0
    //   2. Parcourir questions (for...of) :
    //        si selectedAnswers[q.id] === q.correctAnswer, incrémenter score
    //   3. Appeler onFinish(score) pour transmettre le score à App.js
    //
    // Note : onFinish est passé en prop depuis App.js (finishGame)
    //        Il stocke le score et navigue vers "/results"
    let score = 0;
    for (const q of questions) {
      if (selectedAnswers[q.id] === q.correctAnswer) {
        score++;
      }
    }
    onFinish(score);
  };

  return (
    <div className="container questions overflow-auto p-2 fw-bold">
      <h2>Questions</h2>

      {questions.map((q) => (
        <div key={q.id} className="question-block border p-2 mb-3">
          <div className="question">
            <h3 id="question_title">
              {q.id} : {q.question}
            </h3>
            <br />
            {parseOptions(q.options).map((opt) => {
              const isSelected = selectedAnswers[q.id] === opt;
              return (
                <div
                  key={q.id + "_" + opt}
                  className="option-row d-flex align-items-center"
                >
                  <div className="form-check">
                    <input
                      className="form-check-input"
                      type="radio"
                      name={String(q.id)}
                      id={opt}
                      checked={isSelected}
                      onChange={() => handleSelect(q, opt)}
                    />
                    <label className="form-check-label" htmlFor={opt}>
                      {opt}
                    </label>
                  </div>
                </div>
              );
            })}
          </div>
        </div>
      ))}

      <div className="d-flex justify-content-end mb-4">
        <button className="btn btn-primary" onClick={handleSubmit}>
          Terminer
        </button>
      </div>
    </div>
  );
}

export default QuestionsComponent;
