const BASE_URL =  'http://localhost:8080';

export async function fetchRecipes(query) {
  const res = await fetch(`${BASE_URL}/api/recipe/search?q=${query}`);
  console.log('Fetching recipes with query:', res);
  if (!res.ok) throw new Error('Failed to fetch recipes');
  return res.json();
}

export async function fetchRecipeById(id) {
  const res = await fetch(`${BASE_URL}/api/recipe/find/${id}`);
  if (!res.ok) throw new Error('Failed to fetch recipe');
  return res.json();
}
