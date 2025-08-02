package com.publicAssignment.demo.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;

import org.hibernate.search.engine.search.query.SearchResult;
import org.hibernate.search.mapper.orm.Search;
import org.hibernate.search.mapper.orm.session.SearchSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.publicAssignment.demo.Entity.Recipe;
import com.publicAssignment.demo.Entity.RecipeListResponse;
import com.publicAssignment.demo.Repository.RecipeRepository;
import com.publicAssignment.demo.Service.RecipeService;

import lombok.extern.slf4j.Slf4j;

@Service(value="recipeServiceImpl")
public class RecipeServiceImpl implements RecipeService {
	
	private static final Logger log = LoggerFactory.getLogger(RecipeServiceImpl.class);
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private JdbcTemplate jdbcTemplate; 
	
	@Autowired
    private RecipeRepository recipeRepository;
	
	@Autowired
    private EntityManager entityManager;
	
	@Value("${external.recipe.url}")
	private String RECIPE_API_URL ;

	@Override
	public List<Recipe> loadRecipeeData() throws Exception {
		log.info("Loading recipe data from external API...");
		 RecipeListResponse response = restTemplate.getForObject(RECIPE_API_URL, RecipeListResponse.class);
		 List<Recipe> recipes = response.getRecipes();
		    if (recipes == null) {
		        recipes = new ArrayList<>();
		    }
		 log.info("Number of recipes loaded: {}", recipes.size());
		 if (recipes.isEmpty()) {
			 log.warn("No recipes found in the response.");
		 } else {
			 log.info("Recipes loaded successfully.");
			 		 }
		   for (Recipe recipe : recipes) {
		       try {
		    	   log.info(recipe.id.toString());
		           recipeRepository.save(recipe);
		           log.info("Recipe saved: {}", recipe.name);
		       } catch (Exception e) {
		           log.error("Error saving recipe: {}", recipe.name, e);
		       }
		 }
		   
		return recipes;
	}

	@Override
	public List<Recipe> searchByNameAndCuisine(String keyword) throws Exception {
		log.info("Enter searchByNameAndCuisine with keyword: {}", keyword);
		SearchSession searchSession = Search.session(entityManager);
		log.info("Search session created successfully.",searchSession);
//		 SearchResult<Recipe> result = searchSession.search(Recipe.class)
//			        .where(f -> f.simpleQueryString()
//			            .fields("name", "cuisine")
//			            .matching(keyword + "*")) // Enable prefix match
//			        .fetchAll();
		 
		//List<Recipe> l1 =recipeRepository.findbyNameContainingIgnoreCaseOrCuisineContainingIgnoreCase(keyword);
		List<Recipe> l1 =findRecipesByNameOrCuisineContaining(keyword,keyword);
		
//		String query = "SELECT DISTINCT * FROM RECIPES where name like is ? and CUISINE IS ?)";
//		
//		List<Map<String, Object>> l2 = jdbcTemplate.queryForList(query, keyword, keyword);
		
		log.info(l1.toString());
		
        //log.info("Search completed with {} hits.", result.hits().size());
        
       // return result.hits().stream()
		//		.collect(Collectors.toMap(r -> r.id, r -> r , (r1,r2)-> r1)).values().stream().collect(Collectors.toList());      
		//return l2;
		return l1;
	}

	@Override
	public Recipe findById(Long id) {
		// TODO Auto-generated method stub
		return recipeRepository.findById(id).orElseThrow(() -> new RuntimeException("Recipe not found with id: " + id));
	}

	@Override
	public List<Recipe> findRecipesByNameOrCuisineContaining(String q1,String q2) {
		// TODO Auto-generated method stub
		
		List<Recipe> recipes = recipeRepository.findRecipesByNameContainingOrCuisineContaining(q1,q2);
		return recipes;
	}

	
}
