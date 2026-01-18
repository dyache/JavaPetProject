package edu.kz.demo;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RecipeController.class)
class RecipeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RecipeService recipeService;

    // 7) GET /recipes
    @Test
    void shouldGetAllRecipes() throws Exception {
        when(recipeService.findAll()).thenReturn(List.of(
                new Recipe(1L, "Блины", "На молоке")
        ));

        mockMvc.perform(get("/recipes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Блины"));
    }

    // 8) GET /recipes/{id}
    @Test
    void shouldGetRecipeById() throws Exception {
        when(recipeService.findById(1L)).thenReturn(new Recipe(1L, "Каша", "Овсяная"));

        mockMvc.perform(get("/recipes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Каша"));
    }

    // 9) POST /recipes -> 201 Created
    @Test
    void shouldCreateRecipe() throws Exception {
        when(recipeService.save(any(Recipe.class)))
                .thenReturn(new Recipe(1L, "Омлет", "С сыром"));

        mockMvc.perform(post("/recipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                {
                  "title": "Омлет",
                  "description": "С сыром"
                }
                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Омлет"));
    }

    // 10) DELETE /recipes/{id} -> 204 No Content
    @Test
    void shouldDeleteRecipe() throws Exception {
        mockMvc.perform(delete("/recipes/1"))
                .andExpect(status().isNoContent());

        verify(recipeService).deleteById(1L);
    }
}
