package com.movieflix.movieflix.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.movieflix.movieflix.models.StreamingModel;
public interface StreamingRepository extends JpaRepository<StreamingModel, Long> {

}
