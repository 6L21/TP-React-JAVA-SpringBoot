import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";

function Leaderboard() {
  const [entries, setEntries] = useState([]);
  const [size, setSize] = useState(10);
  const navigate = useNavigate();

  useEffect(() => {
    // TODO (Level 1): Récupérer le leaderboard depuis le backend et mettre à jour `entries`.
    // Étapes :
    // 1) Faire un `fetch(`/api/players/leaderboard?size=${size}`)`.
    // 2) Vérifier `response.ok`, puis `await response.json()`.
    // 3) Appeler `setEntries(data)` où `data` est un tableau d'objets { name, score }.
    // Exemple (pseudo-code) :
    //   fetch(`/api/players/leaderboard?size=${size}`)
    //     .then(r => { if (!r.ok) throw new Error('...'); return r.json(); })
    //     .then(d => setEntries(d))
    //     .catch(e => { console.error('Failed to load leaderboard:', e); setEntries([]); });

    // PLACEHOLDER: on initialise `entries` à vide pour garder le composant rendu sans erreur.
    setEntries([]);
  }, [size]);

  return (
    <div className="leaderboard container p-2 border">
      <h2>Leaderboard</h2>
      <div className="mb-2">
        <label>Top </label>
        <select value={size} onChange={(e) => setSize(Number(e.target.value))}>
          <option value={5}>5</option>
          <option value={10}>10</option>
          <option value={20}>20</option>
        </select>
        <button className="btn btn-secondary ms-2" onClick={() => navigate(-1)}>Retour</button>
      </div>

      <table className="table table-striped">
        <thead>
          <tr>
            <th>Rang</th>
            <th>Pseudo</th>
            <th>Score</th>
          </tr>
        </thead>
        <tbody>
          {entries.map((e, idx) => (
            <tr key={e.name + idx}>
              <td>{idx + 1}</td>
              <td>{e.name}</td>
              <td>{e.score}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default Leaderboard;
