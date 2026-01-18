package edu.kz.demo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "recipes")
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 4000)
    private String description;

    public Recipe() {}

    public Recipe(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

}
