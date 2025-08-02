import React, { useEffect, useState } from 'react';
import { useParams,  useNavigate  } from 'react-router-dom';
import { fetchRecipeById } from '../Services/RecipeService';
function RecipeDetail() {
  const { id } = useParams();
  const [recipe, setRecipe] = useState(null);
  const [error, setError] = useState('');
  const navigate = useNavigate(); // ✅ initialize navigate

  useEffect(() => {
    const loadRecipe = async () => {
      try {
        console.log('Fetching recipe with ID:', id);
        const data = await fetchRecipeById(id);
        console.log('Fetched Recipe:', data);
        setRecipe(data);
      } catch (err) {
        console.error('Error fetching recipe:', err);
        setError('Failed to load recipe details');
      }
    };

    loadRecipe();
  }, [id]);

  if (error) return <p>{error}</p>;
  if (!recipe) return <p>Loading recipe...</p>;

  return (
    <div className="recipe-detail">

       <button
        onClick={() => navigate('/')}
        style={{
          marginBottom: '1rem',
          padding: '8px 16px',
          backgroundColor: '#007bff',
          color: 'white',
          border: 'none',
          borderRadius: '4px',
          cursor: 'pointer'
        }}
      >
        ← Back to Home
      </button>

      <h2>{recipe.name}</h2>
      <p><strong>Cuisine:</strong> {recipe.cuisine}</p>
       <img
          src={recipe.image}
          alt={`${recipe.name}`}
          style={{ width: '400px', borderRadius: '8px', marginTop: '1rem' }}
        />
    </div>
  );
}

export default RecipeDetail;
