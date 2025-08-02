package com.publicAssignment.demo.Service;

import java.util.List;

import com.publicAssignment.demo.Entity.Recipe;

public interface RecipeService {

	List<Recipe> loadRecipeeData() throws Exception;

	List<Recipe> searchByNameAndCuisine(String q) throws Exception;

	Recipe findById(Long id);
	
	List<Recipe> findRecipesByNameOrCuisineContaining(String q1, String q2);

}
