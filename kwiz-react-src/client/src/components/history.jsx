import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';

function HistoryComponent() {
  const [playerName, setPlayerName] = useState(sessionStorage.getItem('playerName') || '');
  const [sessions, setSessions] = useState([]);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  useEffect(() => {
    if (playerName) fetchHistory(playerName);
  }, []);

  const fetchHistory = async (name) => {
    // TODO: Récupérer depuis l'API l'historique des réponses pour le joueur, groupé par session.
    setSessions([]);
  };

  return (
    <div className="container p-2">
      <h2>Historique des réponses</h2>
      <div className="mb-3">
        <label>Pseudo:</label>
        <input value={playerName} onChange={(e) => setPlayerName(e.target.value)} />
        <button className="btn btn-primary ms-2" onClick={() => fetchHistory(playerName)}>Charger</button>
        <button className="btn btn-secondary ms-2" onClick={() => navigate('/')}>Retour</button>
      </div>

      {loading && <div>Chargement...</div>}

      {sessions.length === 0 && !loading && <div>Aucune session trouvée.</div>}

      {sessions.map((s) => (
        <div key={s.sessionId} className="card mb-3">
          <div className="card-header">
            Session: {s.sessionId} &nbsp; <small>Dernière réponse: {s.lastAnsweredAt ? new Date(s.lastAnsweredAt).toLocaleString() : '-'}</small>
          </div>
          <ul className="list-group list-group-flush">
            {s.answers.map((a, idx) => (
              <li key={a.questionId + '_' + idx} className="list-group-item d-flex justify-content-between align-items-center">
                <div>
                  <div><strong>{a.questionId}</strong> - {a.question}</div>
                  <div>Réponse: {a.playerAnswer} &nbsp; | &nbsp; Correcte: {a.correctAnswer}</div>
                </div>
                <div>
                  {a.correct ? (
                    <span className="badge bg-success">✓</span>
                  ) : (
                    <span className="badge bg-danger">✕</span>
                  )}
                </div>
              </li>
            ))}
          </ul>
        </div>
      ))}
    </div>
  );
}

export default HistoryComponent;
