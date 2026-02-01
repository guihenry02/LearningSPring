package com.movieflix.movieflix.mapper;

import java.util.List;

import com.movieflix.movieflix.controller.request.MovieRequest;
import com.movieflix.movieflix.controller.response.CategoryResponse;
import com.movieflix.movieflix.controller.response.MovieResponse;
import com.movieflix.movieflix.controller.response.StreamingResponse;
import com.movieflix.movieflix.models.Category;
import com.movieflix.movieflix.models.MovieModel;
import com.movieflix.movieflix.models.StreamingModel;

import lombok.experimental.UtilityClass;

@UtilityClass
public class MovieMapper {
    public static MovieModel toMovie(MovieRequest movieRequest) {
        
        List<Category> categories = movieRequest.categories().stream()
            .map(categoryId -> Category.builder().id(categoryId).build())
            .toList(); 

        List<StreamingModel> streamings = movieRequest.streamings().stream()
            .map(streamingId -> StreamingModel.builder().id(streamingId).build())
            .toList();
 
        return MovieModel.builder()
            .title(movieRequest.title())
            .description(movieRequest.description())
            .releaseDate(String.valueOf(movieRequest.releaseDate()))
            .rating(movieRequest.rating())
            .categories(categories)
            .streamings(streamings)
            .build();
    }
    
    public static MovieResponse toMovieResponse(MovieModel movieModel) {
        
        List<CategoryResponse> categoryResponses = movieModel.getCategories().stream()
            .map(category -> CategoryMapper.toCategoryResponse(category))
            .toList();

        List<StreamingResponse> streamingResponses = movieModel.getStreamings().stream()
            .map(streaming -> StreamingMapper.toStreamingResponse(streaming))
            .toList();

        
        return MovieResponse.builder()
            .id(movieModel.getId())
            .title(movieModel.getTitle())
            .description(movieModel.getDescription())
            .releaseDate(movieModel.getReleaseDate())
            .rating(movieModel.getRating())
            .categories(categoryResponses)
            .streamings(streamingResponses)
            .build();
    }
}
