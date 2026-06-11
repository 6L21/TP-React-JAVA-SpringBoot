import { useState } from "react";

function HomeComponent(props) {
  const { onStart } = props;
  const [nameInput, setNameInput] = useState("");

  const handleStart = () => {
    const name = nameInput.trim() || "Player";
    sessionStorage.setItem("playerName", name);
    if (onStart) onStart(name);
  };

  return (
    <div className="home-container container d-flex p-2 fw-bold">
      <div className="bienvenue col-md-6 float-start">
        <h1>Bienvenue</h1>
        <p>Entrez votre pseudo</p>
        <input
          type="text"
          placeholder="xx_MichelDu64"
          className="col-md-8 m-2"
          value={nameInput}
          onChange={(e) => setNameInput(e.target.value)}
        />
        <button onClick={handleStart} className="col-md-4 m-2">
          Démarrer
        </button>
      </div>

      <div className="clients col-md-6 float-end p-2 fw-bold border">
        <h1>Mode local</h1>
        <p>Application simplifiée pour un seul joueur.</p>
      </div>
    </div>
  );
}

export default HomeComponent;
