package edu.kz.demo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    public List<Recipe> findAll() {
        return recipeRepository.findAll();
    }

    public Recipe findById(long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Recipe not found: " + id));
    }

    public Recipe save(Recipe recipe) {
        validate(recipe);
        return recipeRepository.save(recipe);
    }

    public Recipe update(long id, Recipe recipe) {
        validate(recipe);
        Recipe existing = findById(id);
        existing.setTitle(recipe.getTitle());
        existing.setDescription(recipe.getDescription());
        return recipeRepository.save(existing);
    }

    public void deleteById(long id) {
        if (!recipeRepository.existsById(id)) {
            throw new IllegalArgumentException("Recipe not found: " + id);
        }
        recipeRepository.deleteById(id);
    }

    private void validate(Recipe recipe) {
        if (recipe == null) throw new IllegalArgumentException("Recipe is null");
        if (recipe.getTitle() == null || recipe.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is blank");
        }
        if (recipe.getDescription() == null || recipe.getDescription().isBlank()) {
            throw new IllegalArgumentException("Description is blank");
        }
    }
}
