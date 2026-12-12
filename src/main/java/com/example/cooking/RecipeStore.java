package com.example.cooking;
import java.util.*;import java.util.concurrent.CopyOnWriteArrayList;import java.util.concurrent.atomic.AtomicLong;
public final class RecipeStore {
 private static final RecipeStore INSTANCE=new RecipeStore(); private final List<Recipe> recipes=new CopyOnWriteArrayList<>(); private final AtomicLong ids=new AtomicLong(4);
 private RecipeStore(){
 recipes.add(new Recipe(1,"Creamy Tuscan Gnocchi","Vegetarian","Pillowy gnocchi in a creamy tomato, spinach and garlic sauce.","500g potato gnocchi\n2 tbsp olive oil\n3 cloves garlic\n150g cherry tomatoes\n100g spinach\n150ml cooking cream","1. Cook gnocchi.\n2. Sauté garlic in olive oil.\n3. Add tomatoes and cook until soft.\n4. Add cream and spinach.\n5. Toss with gnocchi and season.",25));
 recipes.add(new Recipe(2,"Roasted Veggie Bowl","Vegan","Roasted vegetables, grains and lemon tahini dressing.","1 sweet potato\n1 red pepper\n1 courgette\n150g cooked quinoa\n2 tbsp tahini\n1 lemon","1. Heat oven to 200°C.\n2. Chop and season vegetables.\n3. Roast until tender.\n4. Whisk tahini with lemon and water.\n5. Serve over quinoa.",35));
 recipes.add(new Recipe(3,"Classic Pancakes","Breakfast","Fluffy golden pancakes for a slow weekend morning.","150g flour\n1 tbsp sugar\n1 tsp baking powder\n1 egg\n180ml milk\n1 tbsp melted butter","1. Mix dry ingredients.\n2. Whisk wet ingredients.\n3. Combine gently.\n4. Cook small ladles in a buttered pan, flipping once bubbles form.",20));}
 public static RecipeStore get(){return INSTANCE;} public List<Recipe> all(){return new ArrayList<>(recipes);}
 public Recipe find(long id){return recipes.stream().filter(r->r.getId()==id).findFirst().orElse(null);}
 public List<Recipe> search(String q){String s=q.toLowerCase();return recipes.stream().filter(r->r.getTitle().toLowerCase().contains(s)||r.getCategory().toLowerCase().contains(s)||r.getDescription().toLowerCase().contains(s)).toList();}
 public void add(String t,String c,String d,String i,String m,int time){recipes.add(new Recipe(ids.getAndIncrement(),t,c,d,i,m,time));}
 public void delete(long id){recipes.removeIf(r->r.getId()==id);}
}
