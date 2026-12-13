package com.mastermartini.backend.content;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "contents")
public class Content {

    @Id
    private String id;

    @NotBlank(message = "El tipo es obligatorio")
    @Pattern(regexp = "RECIPE|VIDEO|COURSE", message = "El tipo debe ser RECIPE, VIDEO o COURSE")
    private String type;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 80, message = "El título admite máximo 80 caracteres")
    private String title;

    @Size(max = 300, message = "La descripción admite máximo 300 caracteres")
    private String description;

    @NotBlank(message = "La categoría es obligatoria")
    @Size(max = 40, message = "La categoría admite máximo 40 caracteres")
    private String category;

    @PositiveOrZero(message = "Las porciones no pueden ser negativas")
    private Integer portions;

    @Column(length = 2000)
    private String ingredients;

    @Column(length = 2000)
    private String steps;

    @PositiveOrZero(message = "La duración no puede ser negativa")
    private Integer durationMinutes;

    private String url;

    @PositiveOrZero(message = "La duración no puede ser negativa")
    private Integer durationHours;

    private String level;

    @Column(length = 2000)
    private String lessons;

    public Content() {
    }

    public Content(String id, String type, String title, String description, String category) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.description = description;
        this.category = category;
    }

    @PrePersist
    @PreUpdate
    void completarDescripcion() {
        if (description == null) {
            description = "";
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Integer getPortions() { return portions; }
    public void setPortions(Integer portions) { this.portions = portions; }
    public String getIngredients() { return ingredients; }
    public void setIngredients(String ingredients) { this.ingredients = ingredients; }
    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public Integer getDurationHours() { return durationHours; }
    public void setDurationHours(Integer durationHours) { this.durationHours = durationHours; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getLessons() { return lessons; }
    public void setLessons(String lessons) { this.lessons = lessons; }
}
