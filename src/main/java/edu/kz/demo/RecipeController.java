package edu.kz.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    private static final Logger log =
            LoggerFactory.getLogger(RecipeController.class);

    private final RecipeService recipeService;

    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public List<Recipe> getAll() {
        log.info("GET /recipes - request to get all recipes");

        List<Recipe> recipes = recipeService.findAll();

        log.info("GET /recipes - returned {} recipes", recipes.size());
        return recipes;
    }

    @GetMapping("/{id}")
    public Recipe getById(@PathVariable long id) {
        log.info("GET /recipes/{} - request to get recipe by id", id);

        Recipe recipe = recipeService.findById(id);

        log.debug("GET /recipes/{} - recipe found: {}", id, recipe.getTitle());
        return recipe;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Recipe create(@RequestBody Recipe recipe) {
        log.info("POST /recipes - create recipe with title='{}'",
                recipe.getTitle());

        Recipe saved = recipeService.save(recipe);

        log.info("POST /recipes - recipe created with id={}", saved.getId());
        return saved;
    }

    @PutMapping("/{id}")
    public Recipe update(@PathVariable long id, @RequestBody Recipe recipe) {
        log.info("PUT /recipes/{} - update recipe", id);

        Recipe updated = recipeService.update(id, recipe);

        log.info("PUT /recipes/{} - recipe updated", id);
        return updated;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        log.warn("DELETE /recipes/{} - delete recipe", id);

        recipeService.deleteById(id);

        log.warn("DELETE /recipes/{} - recipe deleted", id);
    }
}
