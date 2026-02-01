package com.movieflix.movieflix.mapper;

import com.movieflix.movieflix.controller.request.CategoryRequest;

import lombok.experimental.UtilityClass;
import com.movieflix.movieflix.models.Category;
import com.movieflix.movieflix.controller.response.CategoryResponse;
@UtilityClass   
public class CategoryMapper {

    public static Category toCategory(CategoryRequest categoryRequest) {
        return Category
                .builder()
                .name(categoryRequest.name())
                .build();
    }

    public static CategoryResponse toCategoryResponse(Category category) {
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
