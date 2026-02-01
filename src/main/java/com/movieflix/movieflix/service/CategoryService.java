package com.movieflix.movieflix.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.movieflix.movieflix.controller.response.CategoryResponse;
import com.movieflix.movieflix.mapper.CategoryMapper;
import com.movieflix.movieflix.models.Category;
import com.movieflix.movieflix.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository categoryRepository;

    public List<CategoryResponse> findAll() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(category -> CategoryMapper.toCategoryResponse(category)).toList();
    }

    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    public CategoryResponse findById(Long id) {
        return categoryRepository.findById(id).map(CategoryMapper::toCategoryResponse).orElse(null);
    }
    
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

}
