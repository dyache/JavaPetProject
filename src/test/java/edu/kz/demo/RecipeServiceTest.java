package edu.kz.demo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RecipeServiceTest {

    @Mock
    private RecipeRepository recipeRepository;

    @InjectMocks
    private RecipeService recipeService;

    // 1) findAll
    @Test
    void shouldReturnAllRecipes() {
        when(recipeRepository.findAll()).thenReturn(List.of(
                new Recipe(1L, "Borsh", "Hot soup"),
                new Recipe(2L, "Plov", "Rice")
        ));

        List<Recipe> result = recipeService.findAll();

        assertEquals(2, result.size());
        verify(recipeRepository).findAll();
    }

    // 2) findById success
    @Test
    void shouldReturnRecipeById() {
        when(recipeRepository.findById(1L))
                .thenReturn(Optional.of(new Recipe(1L, "Pizza", "Margarita")));

        Recipe result = recipeService.findById(1L);

        assertEquals("Pizza", result.getTitle());
    }

    // 3) findById not found -> exception
    @Test
    void shouldThrowWhenRecipeNotFound() {
        when(recipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> recipeService.findById(99L));
    }

    // 4) save success
    @Test
    void shouldSaveRecipe() {
        Recipe input = new Recipe(null, "Salad", "Caesar");
        Recipe saved = new Recipe(10L, "Salad", "Caesar");

        when(recipeRepository.save(any(Recipe.class))).thenReturn(saved);

        Recipe result = recipeService.save(input);

        assertNotNull(result.getId());
        assertEquals("Salad", result.getTitle());
        verify(recipeRepository).save(any(Recipe.class));
    }

    // 5) save validation error
    @Test
    void shouldRejectBlankTitleOnSave() {
        Recipe bad = new Recipe(null, "  ", "Desc");
        assertThrows(IllegalArgumentException.class, () -> recipeService.save(bad));
        verifyNoInteractions(recipeRepository);
    }

    // 6) delete not found -> exception
    @Test
    void shouldThrowOnDeleteIfNotExists() {
        when(recipeRepository.existsById(5L)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> recipeService.deleteById(5L));
        verify(recipeRepository).existsById(5L);
        verify(recipeRepository, never()).deleteById(anyLong());
    }
}
