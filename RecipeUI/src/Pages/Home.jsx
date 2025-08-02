import React, { useState, useEffect } from 'react';
import {fetchRecipes} from '../Services/RecipeService'; // Adjust the import path as necessary
import { Link } from 'react-router-dom';
import './Home.css';


function Home() {
  const [query, setQuery] = useState('');
  const [recipes, setRecipes] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [showDropdown, setShowDropdown] = useState(false);

  const DEBOUNCE_DELAY = 400;

  useEffect(() => {
    const timeoutId = setTimeout(() => {
      if (query.trim()) {
        searchRecipes(query);
      } else {
        setRecipes([]);
        setShowDropdown(false);
      }
    }, DEBOUNCE_DELAY);

    return () => clearTimeout(timeoutId);
  }, [query]);

  const searchRecipes = async (searchText) => {
    setLoading(true);
    setError('');
    try {
      const data = await fetchRecipes(searchText);
      console.log('Fetched Recipes:', data);
      setRecipes(data);
      setShowDropdown(true);
    } catch (e) {
      console.error('API fetch failed:', e);
      setError('Failed to fetch recipes.');
      setShowDropdown(false);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="home-container">
      <h1>Recipe Finder</h1>
      <div className="search-box">
        <input
          type="text"
          value={query}
          placeholder="Search recipes..."
          onChange={(e) => setQuery(e.target.value)}
          onFocus={() => {
            if (recipes.length) setShowDropdown(true);
          }}
          onBlur={() => {
            setTimeout(() => setShowDropdown(false), 200);
          }}
        />

        {showDropdown && recipes.length > 0 && (
          <ul className="dropdown-list">
            {recipes.map((recipe) => (
              <li key={recipe.id}>
                <Link to={`/recipes/${recipe.id}`}>
                  <strong>{recipe.name}</strong> – {recipe.cuisine}
                </Link>
              </li>
            ))}
          </ul>
        )}
      </div>

      {loading && <p>Loading...</p>}
      {error && <p className="error">{error}</p>}
    </div>
  );
}

export default Home;