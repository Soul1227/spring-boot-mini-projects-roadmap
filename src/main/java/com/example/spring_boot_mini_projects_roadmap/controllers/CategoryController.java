package com.example.spring_boot_mini_projects_roadmap.controllers;

import com.example.spring_boot_mini_projects_roadmap.models.Category;
import com.example.spring_boot_mini_projects_roadmap.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @PostMapping("/create")
    public ResponseEntity<Category> CreateCategory(@RequestBody Category category){
        Category categorySaved = categoryService.CreateCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(categorySaved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> FindById(@PathVariable String id){
        Category categoryFound = categoryService.FindById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(categoryFound);
    }
}
