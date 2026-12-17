package com.ijson.movieflix.controllers;

import com.ijson.movieflix.controllers.request.MovieRequest;
import com.ijson.movieflix.controllers.response.MovieResponse;
import com.ijson.movieflix.entities.Movie;
import com.ijson.movieflix.mapper.MovieMapper;
import com.ijson.movieflix.services.CategoryService;
import com.ijson.movieflix.services.MovieService;
import com.ijson.movieflix.services.StreamingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movie")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;
    private final CategoryService categoryService;
    private final StreamingService streamingService;

    @PostMapping()
    public ResponseEntity<MovieResponse> create(@RequestBody MovieRequest movieRequest) {
        Movie movie = MovieMapper.toMovie(movieRequest);
        Movie mappedMovie = movieService.create(movie);

        return ResponseEntity
                .status(201)
                .body(MovieMapper.toResponse(mappedMovie));
    }

    @GetMapping()
    public ResponseEntity<List<MovieResponse>> findAll() {
      List<MovieResponse> mappedMovies = movieService.findAll()
              .stream()
              .map(MovieMapper::toResponse)
              .toList();

      return ResponseEntity
              .status(200)
              .body(mappedMovies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> findById(@PathVariable Long id) {
        return ResponseEntity
                .ok()
                .body(MovieMapper.toResponse(movieService.findById(id)));
    }

    @GetMapping("/search/{query}/{id}")
    public ResponseEntity<List<MovieResponse>> findByCategoryIdOrStreamingId(
            @PathVariable Long id, @PathVariable String query
    ) {
        if(query.equals("category")) {
            if(categoryService.findById(id).isEmpty())
                return ResponseEntity.notFound().build();
        }

        if(query.equals("streaming")) {
            if(streamingService.findById(id).isEmpty()) {
                return ResponseEntity.notFound().build();
            }
        }

        List<MovieResponse> moviesByQuery = query.equals("category") ?
                movieService.findByCategoryId(id)
                        .stream()
                        .map(MovieMapper::toResponse)
                        .toList() :
                movieService.findByStreamingId(id)
                        .stream()
                        .map(MovieMapper::toResponse)
                        .toList();

        return ResponseEntity
                .status(200)
                .body(moviesByQuery);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> update(@PathVariable Long id, @RequestBody MovieRequest request) {
        return movieService.update(id, MovieMapper.toMovie(request))
                .map(MovieMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity
                .ok()
                .build();
    }
}
