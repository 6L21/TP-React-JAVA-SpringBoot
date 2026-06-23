import { useEffect, useState } from "react";

function ResultsComponent(props) {
  const { playerName, score } = props;
  const [gif, setGif] = useState("");

  useEffect(() => {
    // optional: fetch a celebratory gif
    fetch("https://api.giphy.com/v1/gifs/KZ9I2l0rT8LFMtwTJN?api_key=CXkhRW3Q0TeTxmVTA7nAwobaKwkeQI5S")
      .then((r) => r.json())
      .then((d) => setGif(d.data.images.original.url))
      .catch(() => {});

    // TODO: FEAT-SCORE-8 - Sauvegarder le score dans le backend au chargement de la page
    // Consigne:
    // 1. Vérifier que playerName et score existent
    // 2. Faire un fetch PUT vers /api/players/{playerName}/score?score={score}
    // 3. Utiliser encodeURIComponent(playerName) pour gérer les noms avec espaces
    // 4. Gérer les erreurs avec .catch()
    // Indice: Utiliser useEffect avec [playerName, score] comme dépendances
  }, []);

  return (
    <div className="results container p-2 fw-bold border">
      <h2>Résultats</h2>

      <div className="row container-fluid">
        <div className="col-md-6 float-start">
          <table className="table table-striped">
            <thead>
              <tr>
                <th>Pseudo</th>
                <th>Score</th>
              </tr>
            </thead>
            <tbody>
              <tr>
                <td>{playerName || sessionStorage.getItem("playerName")}</td>
                <td>{score != null ? score : "-"}</td>
              </tr>
            </tbody>
          </table>
        </div>

        <div className="col-md-4 d-flex float-end">
          {gif && (
            <div>
              <img src={gif} alt="Celebration" style={{ maxWidth: 300 }} />
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default ResultsComponent;
