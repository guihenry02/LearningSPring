package com.movieflix.movieflix.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.movieflix.movieflix.controller.request.MovieRequest;
import com.movieflix.movieflix.mapper.MovieMapper;
import com.movieflix.movieflix.models.MovieModel;
import com.movieflix.movieflix.repository.MovieRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    
    public MovieModel createMovie(MovieRequest movie) {
        // Implementation for creating a movie will go here
        return movieRepository.save(MovieMapper.toMovie(movie));
    }

    public List<MovieModel> getAllMovies() {
        // Implementation for retrieving all movies will go here
        return movieRepository.findAll();
    }
}