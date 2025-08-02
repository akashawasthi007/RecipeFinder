package com.publicAssignment.demo.Entity;

import java.util.List;

import lombok.ToString;

@ToString
public class RecipeListResponse {
    private List<Recipe> recipes;

    public List<Recipe> getRecipes() {
        return recipes;
    }

    public void setRecipes(List<Recipe> recipes) {
        this.recipes = recipes;
    }
    
}