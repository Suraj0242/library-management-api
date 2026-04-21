package com.example.libraryManagement.controller;

import com.example.libraryManagement.entity.Category;
import com.example.libraryManagement.service.CategoryService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private  final CategoryService categoryService;

    CategoryController(CategoryService categoryService){
        this.categoryService = categoryService ;
    }

    @PostMapping
    public Category createCategory(@RequestBody Category category){
        return categoryService.createCategory(category);
    }

}
