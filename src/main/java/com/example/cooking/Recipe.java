package com.example.cooking;
public class Recipe {
 private final long id; private final String title,category,description,ingredients,instructions; private final int cookingTime;
 public Recipe(long id,String title,String category,String description,String ingredients,String instructions,int cookingTime){this.id=id;this.title=title;this.category=category;this.description=description;this.ingredients=ingredients;this.instructions=instructions;this.cookingTime=cookingTime;}
 public long getId(){return id;} public String getTitle(){return title;} public String getCategory(){return category;} public String getDescription(){return description;} public String getIngredients(){return ingredients;} public String getInstructions(){return instructions;} public int getCookingTime(){return cookingTime;}
}
