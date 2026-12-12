package com.ijson.movieflix.services;

import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Movie;
import com.ijson.movieflix.repositories.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public Movie create(Movie movie) {
      return movieRepository.save(movie);
    };

    public List<Movie> findAll() { return movieRepository.findAll(); };

    public Movie findById(Long id) {
        Optional<Movie> foundMovie = movieRepository.findById(id);

        return foundMovie.orElse(null);
    };

    public List<Movie> findByCategoryId(Long categoryId) {
      return movieRepository.findAll()
              .stream()
              .filter(movie -> movie.getCategories()
                        .stream()
                        .anyMatch(category -> category.getId().equals(categoryId)))
              .toList();
    };

    public List<Movie> findByStreamingId(Long streamingId) {
        return movieRepository.findAll()
                .stream()
                .filter(movie -> movie.getStreaming()
                        .stream()
                        .anyMatch(streaming -> streaming.getId().equals(streamingId))
                ).toList();
    }

    public void delete(Long id) { movieRepository.deleteById(id); };
}
