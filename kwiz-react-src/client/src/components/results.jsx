import { useEffect, useRef, useState } from "react";
import { useNavigate } from "react-router-dom";

function ResultsComponent(props) {
  const { playerName, score } = props;
  const [gif, setGif] = useState("");
  // Empêche le double envoi du PUT en dev (React 18 StrictMode monte/démonte
  // puis remonte les composants, ce qui déclenche useEffect deux fois).
  const scoreSavedRef = useRef(false);

  useEffect(() => {
    // optional: fetch a celebratory gif
    fetch("https://api.giphy.com/v1/gifs/KZ9I2l0rT8LFMtwTJN?api_key=CXkhRW3Q0TeTxmVTA7nAwobaKwkeQI5S")
      .then((r) => r.json())
      .then((d) => setGif(d.data.images.original.url))
      .catch(() => {});

    // Sauvegarde du score dans le backend au chargement de la page
    if (!playerName || score == null || scoreSavedRef.current) {
      return;
    }
    scoreSavedRef.current = true;

    fetch("api/players/" + encodeURIComponent(playerName) + "/score?score=" + score, {
      method: "PUT",
    }).then((response) => {
      if (!response.ok) {
        throw new Error("Failed to save score");
      }
    }).catch((error) => {
      console.error("Failed to save score:", error);
      alert("Impossible de sauvegarder le score");
    });
  }, [playerName, score]);

  const navigate = useNavigate();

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
      <div className="mt-2">
        <button className="btn btn-primary me-2" onClick={() => navigate('/leaderboard')}>Voir le leaderboard</button>
        <button className="btn btn-secondary" onClick={() => navigate('/history')}>Voir l'historique</button>
      </div>
    </div>
  );
}

export default ResultsComponent;
