package com.movieflix.movieflix.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movieflix.movieflix.controller.request.CategoryRequest;
import com.movieflix.movieflix.mapper.CategoryMapper;
import com.movieflix.movieflix.controller.response.CategoryResponse;
import com.movieflix.movieflix.models.Category;
import com.movieflix.movieflix.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/movieflix/categories")
@RequiredArgsConstructor
public class CategoryController {
     
    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getAllCategories() {
        return categoryService.findAll();
    }

    @PostMapping("/create")
    public CategoryResponse createCategory(@RequestBody CategoryRequest category) {
        Category categoryEntity = CategoryMapper.toCategory(category);
        Category savedCategory = categoryService.saveCategory(categoryEntity);
        return CategoryMapper.toCategoryResponse(savedCategory);
    }

    @GetMapping("/findById/{id}")
    public CategoryResponse getCategoryById(@PathVariable("id") Long id) {
        return categoryService.findById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteCategory(@PathVariable("id") Long id) {
        categoryService.deleteCategory(id);
    }
}