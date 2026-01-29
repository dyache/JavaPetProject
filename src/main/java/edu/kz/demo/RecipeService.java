package edu.kz.demo;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RecipeService {

  private final RecipeRepository recipeRepository;

  public RecipeService(RecipeRepository recipeRepository) {
    this.recipeRepository = recipeRepository;
  }

  public List<Recipe> findAll() {
    log.info("findAll(): fetching all recipes");
    List<Recipe> recipes = recipeRepository.findAll();
    log.debug("findAll(): fetched {} recipes", recipes.size());
    return recipes;
  }

  public Recipe findById(long id) {
    log.info("findById({}): fetching recipe", id);

    return recipeRepository.findById(id).orElseThrow(() -> {
      log.warn("findById({}): recipe not found", id);
      return new IllegalArgumentException("Recipe not found: " + id);
    });
  }

  public Recipe save(Recipe recipe) {
    log.info("save(): creating recipe (title='{}')",
             recipe != null ? recipe.getTitle() : null);

    validate(recipe);

    assert recipe != null;
    Recipe saved = recipeRepository.save(recipe);
    log.info("save(): recipe created with id={}", saved.getId());
    return saved;
  }

  public Recipe update(long id, Recipe recipe) {
    log.info("update({}): updating recipe", id);

    validate(recipe);

    Recipe existing = findById(id);
    existing.setTitle(recipe.getTitle());
    existing.setDescription(recipe.getDescription());

    Recipe updated = recipeRepository.save(existing);
    log.info("update({}): recipe updated", id);
    return updated;
  }

  public void deleteById(long id) {
    log.warn("deleteById({}): deleting recipe", id);

    if (!recipeRepository.existsById(id)) {
      log.warn("deleteById({}): recipe not found", id);
      throw new IllegalArgumentException("Recipe not found: " + id);
    }

    recipeRepository.deleteById(id);
    log.warn("deleteById({}): recipe deleted", id);
  }

  private void validate(Recipe recipe) {
    if (recipe == null) {
      log.error("validate(): recipe is null");
      throw new IllegalArgumentException("Recipe is null");
    }

    if (recipe.getTitle() == null || recipe.getTitle().isBlank()) {
      log.error("validate(): title is blank");
      throw new IllegalArgumentException("Title is blank");
    }

    if (recipe.getDescription() == null || recipe.getDescription().isBlank()) {
      log.error("validate(): description is blank");
      throw new IllegalArgumentException("Description is blank");
    }

    log.debug("validate(): ok (title='{}')", recipe.getTitle());
  }

  public List<Recipe> findByTitleContains(String titlePart) {
    log.info("findByTitleContains('{}'): searching recipes", titlePart);

    if (titlePart == null || titlePart.isBlank()) {
      log.warn("findByTitleContains(): titlePart is blank");
      throw new IllegalArgumentException("Title part is blank");
    }

    List<Recipe> recipes =
        recipeRepository.findByTitleContainingIgnoreCase(titlePart);
    log.debug("findByTitleContains(): found {} recipes", recipes.size());

    return recipes;
  }
}
