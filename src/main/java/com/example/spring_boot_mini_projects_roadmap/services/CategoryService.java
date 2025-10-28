package com.example.spring_boot_mini_projects_roadmap.services;

import com.example.spring_boot_mini_projects_roadmap.models.Category;
import com.example.spring_boot_mini_projects_roadmap.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;

    public Category FindById(String id){
        return categoryRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Category CreateCategory(Category category){
        return categoryRepository.save(category);
    }
}
