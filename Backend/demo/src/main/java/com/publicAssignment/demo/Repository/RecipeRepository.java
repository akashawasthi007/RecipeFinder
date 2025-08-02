package com.publicAssignment.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.publicAssignment.demo.Entity.Recipe;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
	
	List<Recipe> findRecipesByNameContainingOrCuisineContaining(String q1,String q2);
	
}
