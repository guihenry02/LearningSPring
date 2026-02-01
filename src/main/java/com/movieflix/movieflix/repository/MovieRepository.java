package com.movieflix.movieflix.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<com.movieflix.movieflix.models.MovieModel, Long> {
    
}