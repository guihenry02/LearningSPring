package com.movieflix.movieflix.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movieflix.movieflix.controller.request.MovieRequest;
import com.movieflix.movieflix.controller.response.MovieResponse;
import com.movieflix.movieflix.mapper.MovieMapper;
import com.movieflix.movieflix.service.MovieService;

import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/movieflix/movies")
@RequiredArgsConstructor

public class MovieController {
    private final MovieService movieService;

    @PostMapping("/create")
    public MovieResponse createMovie(@RequestBody MovieRequest movieRequest) {
        return MovieMapper.toMovieResponse(movieService.createMovie(movieRequest));
    }

    @GetMapping
    public List<MovieResponse> getAllMovies() {
        return movieService.getAllMovies().stream()
                .map(MovieMapper::toMovieResponse)
                .toList();
    } 

}
