package com.example.spring_boot_mini_projects_roadmap.controllers;

import com.example.spring_boot_mini_projects_roadmap.DTOs.CategoryRequestDTO;
import com.example.spring_boot_mini_projects_roadmap.DTOs.CategoryResponseDTO;
import com.example.spring_boot_mini_projects_roadmap.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    /*
     * Post
     */

    @PostMapping("/create")
    public ResponseEntity<CategoryResponseDTO> CreateCategory(@RequestBody CategoryRequestDTO categoryRequestDTO){
        CategoryResponseDTO categorySaved = categoryService.CreateCategory(categoryRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(categorySaved);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<CategoryResponseDTO>> CreateCategoriesBatch(@RequestBody List<CategoryRequestDTO> categoryRequestDTOList){
        List<CategoryResponseDTO> categoriesSaved = categoryService.createBatch(categoryRequestDTOList);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriesSaved);
    }

    /*
     * Get
     */

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> FindById(@PathVariable String id){
        CategoryResponseDTO categoryFound = categoryService.FindById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(categoryFound);
    }
}
