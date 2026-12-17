package com.ijson.movieflix.services;

import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Movie;
import com.ijson.movieflix.entities.Streaming;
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
    private final CategoryService categoryService;
    private final StreamingService streamingService;

    public Movie create(Movie movie) {
        movie.setCategories(this.findCategories(movie.getCategories()));
        movie.setStreaming(this.findStreaming(movie.getStreaming()));

        return movieRepository.save(movie);
    };

    public List<Movie> findAll() { return movieRepository.findAll(); };

    public Movie findById(Long id) {
        Optional<Movie> foundMovie = movieRepository.findById(id);

        return foundMovie.orElse(null);
    };

    public List<Movie> findByCategoryIdOrStreamingId(Long categoryId, Long streamingId) {
        return movieRepository.findByCategoryIdOrStreamingId(categoryId, streamingId);
    }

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


    public Optional<Movie> update(Long id, Movie updatedMovie) {
        Optional<Movie> foundMovie = movieRepository.findById(id);

        if(foundMovie.isPresent()) {
            List<Category> categories = this.findCategories(updatedMovie.getCategories());
            List<Streaming> streaming = this.findStreaming(updatedMovie.getStreaming());

            Movie movie = foundMovie.get();
            movie.setTitle(updatedMovie.getTitle());
            movie.setDescription(updatedMovie.getDescription());
            movie.setReleaseDate(updatedMovie.getReleaseDate());
            movie.setRating(updatedMovie.getRating());

            movie.getCategories().clear();
            movie.getCategories().addAll(categories);

            movie.getStreaming().clear();
            movie.getStreaming().addAll(streaming);

            movieRepository.save(movie);
            return Optional.of(movie);
        }
        return Optional.empty();
    };

    private List<Category> findCategories(List<Category> categories) {
        List<Category> foundCategories = new ArrayList<>();

        categories.forEach(category -> {
            var foundCategory = categoryService.findById(category.getId());

            if (foundCategory.isEmpty())
                throw new RuntimeException("Category with ID " + category.getId() + " not found");

            foundCategories.add(foundCategory.get());
        });

        return foundCategories;
    };

    private List<Streaming> findStreaming(List<Streaming> streaming) {
        List<Streaming> foundStreaming = new ArrayList<>();

        streaming.forEach(category -> {
            streamingService.findById(category.getId())
                    .ifPresent(foundStreaming::add);
        });

        return foundStreaming;
    };
}
