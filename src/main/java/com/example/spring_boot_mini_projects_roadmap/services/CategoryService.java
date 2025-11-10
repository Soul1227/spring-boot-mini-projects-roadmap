package com.example.spring_boot_mini_projects_roadmap.services;

import com.example.spring_boot_mini_projects_roadmap.DTOs.CategoryRequestDTO;
import com.example.spring_boot_mini_projects_roadmap.DTOs.CategoryResponseDTO;
import com.example.spring_boot_mini_projects_roadmap.models.Category;
import com.example.spring_boot_mini_projects_roadmap.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


import static com.example.spring_boot_mini_projects_roadmap.utils.ServiceUtils.CastToUUID;

@Service
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    public CategoryResponseDTO FindById(String id) {
        return CategoryResponseDTO.formResponse(categoryRepository.findById(CastToUUID(id)).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }

    public CategoryResponseDTO CreateCategory(CategoryRequestDTO categoryRequestDTO) {
        Category newCategory = new Category();
        newCategory.setName(categoryRequestDTO.getName());
        newCategory.setDescription(categoryRequestDTO.getDescription());
        categoryRepository.save(newCategory);
        return CategoryResponseDTO.formResponse(newCategory);
    }

    /**
     * Crea múltiples categorías a partir de una lista de DTOs.
     */
    public List<CategoryResponseDTO> createBatch(List<CategoryRequestDTO> categoriesDto) {

        // 1. Mapear la lista de DTOs a una lista de Entidades Category
        List<Category> newCategories = categoriesDto.stream()
                .map(dto -> {
                    // Reutilizamos la lógica de mapeo que ya tenemos
                    Category newCategory = new Category();
                    newCategory.setName(dto.getName());
                    newCategory.setDescription(dto.getDescription());
                    return newCategory;
                })
                .toList();
        // 2. Usar saveAll para una inserción eficiente en la base de datos
        categoryRepository.saveAll(newCategories);

        return newCategories.stream().map(dto -> {
            CategoryResponseDTO responseDTO = new CategoryResponseDTO();
            responseDTO.setName(dto.getName());
            responseDTO.setDescription(dto.getDescription());
            return responseDTO;
        }).toList();
    }
}