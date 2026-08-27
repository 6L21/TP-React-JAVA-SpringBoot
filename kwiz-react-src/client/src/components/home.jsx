import { useState, useEffect } from "react";

function HomeComponent(props) {
  const { onStart } = props;
  const [nameInput, setNameInput] = useState("");
  const [categories, setCategories] = useState([]);
  const [selectedCategory, setSelectedCategory] = useState("");

  useEffect(() => {
    // TODO (Level 2): Récupérer la liste des catégories depuis
    // `GET /api/questions/categories` via `fetch` dans ce `useEffect` et
    // appeler `setCategories(...)` avec le tableau retourné. Utiliser
    // l'API Fetch et gérer les erreurs réseau.
    fetch("/api/questions/categories")
      .then((response) => response.json())
      .then((data) => setCategories(data))
      .catch((error) => console.error("Error fetching categories:", error));
  }, []);

  const handleStart = () => {
    const name = nameInput.trim() || "Player";
    sessionStorage.setItem("playerName", name);
    // TODO (Level 2): Transmettre le `selectedCategory` au moment du démarrage
    // en appelant la callback `onStart(name, selectedCategory)` fournie par l'app.    
    if (onStart) onStart(name, selectedCategory);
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
        <div className="m-2">
          <label>Catégorie:&nbsp;</label>
          <select value={selectedCategory} onChange={(e) => setSelectedCategory(e.target.value)}>
            <option value="">Toutes</option>
            {categories.map((c) => (
              <option key={c} value={c}>{c}</option>
            ))}
          </select>
        </div>
      </div>

      <div className="clients col-md-6 float-end p-2 fw-bold border">
        <h1>Mode local</h1>
        <p>Application simplifiée pour un seul joueur.</p>
      </div>
    </div>
  );
}

export default HomeComponent;
