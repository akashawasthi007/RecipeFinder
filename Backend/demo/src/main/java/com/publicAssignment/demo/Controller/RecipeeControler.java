package com.publicAssignment.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.publicAssignment.demo.Entity.Recipe;
import com.publicAssignment.demo.Service.RecipeService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/recipe")
public class RecipeeControler {
	
	@Autowired
	private RecipeService recipeService;	
	
	private static final Logger log = LoggerFactory.getLogger(RecipeeControler.class);
	
	/*@GetMapping("/load")
	public ResponseEntity<List<Recipe>> loadRecipee() {
		
		List<Recipe> recipes = new ArrayList<>();
		try {
			recipes = recipeService.loadRecipeeData();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(recipes);		
	}	*/
	
	 @GetMapping("/search")
	    public ResponseEntity<List<Recipe>> search(@RequestParam String q) {
		 try {
		 	List<Recipe> recipes = new ArrayList<>();
		 	log.info("Searching for recipes with query: {}", q);
		 	recipes = recipeService.searchByNameAndCuisine(q);
		 	return ResponseEntity.status(HttpStatus.OK).body(recipes);		
		 } catch (Exception e) {
			 log.error("Error occurred while searching for recipes: {}", e.getMessage());
			 throw new RuntimeException("Error occurred while searching for recipes", e);
		 }
	    }
	 
	 @GetMapping("/find/{id}")
	    public ResponseEntity<Recipe> findById(@PathVariable Long id) {
		 	Recipe recipes = new Recipe();
		 	log.info("Searching for recipes with query: {}", id);
		 	recipes = recipeService.findById(id);
		 	return ResponseEntity.status(HttpStatus.OK).body(recipes);		
	    }
	
	

}
