package com.movieflix.movieflix.controller.response;

import java.util.List;

import lombok.Builder;
@Builder
public record MovieResponse(Long id,
                            String title,
                            String description,
                            String releaseDate,
                            double rating,
                            List<CategoryResponse> categories,
                            List<StreamingResponse> streamings
) {
    
}