package edu.kz.demo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
  List<Recipe> findByTitleContainingIgnoreCase(String title);
}
