package com.publicAssignment.demo;

import javax.persistence.EntityManager;

import org.hibernate.search.mapper.orm.Search;
import org.hibernate.search.mapper.orm.session.SearchSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.publicAssignment.demo.Service.RecipeService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) throws Exception {
		
		//SpringApplication.run(DemoApplication.class, args);
		RecipeService recipeService = (RecipeService) SpringApplication.run(DemoApplication.class, args).getBean("recipeServiceImpl");
		recipeService.loadRecipeeData();
	}
	
	@Autowired
    private EntityManager entityManager;
	
	    public void run(ApplicationArguments args) throws Exception {
	        SearchSession searchSession = Search.session(entityManager);
	        searchSession.massIndexer().startAndWait();
	    }

}
