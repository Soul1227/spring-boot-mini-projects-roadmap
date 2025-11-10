package com.example.spring_boot_mini_projects_roadmap.DTOs;

import com.example.spring_boot_mini_projects_roadmap.models.Category;
import org.springframework.http.ResponseEntity;

import java.util.Date;
import java.util.UUID;


public class CategoryResponseDTO {

    private UUID id;
    private String name;
    private String description;
    private Date creationDate;

    public CategoryResponseDTO() {
    }

    public CategoryResponseDTO(UUID id, String name, String description, Date creationDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.creationDate = creationDate;
    }

    public static CategoryResponseDTO formResponse(Category category){
        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
        categoryResponseDTO.setName(category.getName());
        categoryResponseDTO.setDescription(category.getDescription());
        return categoryResponseDTO;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }
}
