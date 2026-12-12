package com.ijson.movieflix.mapper;

import com.ijson.movieflix.controllers.request.MovieRequest;
import com.ijson.movieflix.controllers.response.CategoryResponse;
import com.ijson.movieflix.controllers.response.MovieResponse;
import com.ijson.movieflix.controllers.response.StreamingResponse;
import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Movie;
import com.ijson.movieflix.entities.Streaming;
import lombok.experimental.UtilityClass;

import java.util.List;

@UtilityClass
public class MovieMapper {
    public static Movie toMovie(MovieRequest movieRequest) {
        List<Category> categories = movieRequest.categories()
                .stream()
                .map(categoryId -> Category.builder().id(categoryId).build())
                .toList();

        List<Streaming> streaming = movieRequest.streaming()
                .stream()
                .map(streamingId -> Streaming.builder().id(streamingId).build())
                .toList();

        return Movie
                .builder()
                .title(movieRequest.title())
                .description(movieRequest.description())
                .rating(movieRequest.rating())
                .releaseDate(movieRequest.releaseDate())
                .categories(categories)
                .streaming(streaming)
                .build();
    }

    public static MovieResponse toResponse(Movie movie) {
        List<CategoryResponse> categories = movie.getCategories()
                .stream()
                .map(CategoryMapper::toResponse)
                .toList();

        List<StreamingResponse> streamings = movie.getStreaming()
                .stream()
                .map(StreamingMapper::toResponse)
                .toList();

        return MovieResponse
                .builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .description(movie.getDescription())
                .rating(movie.getRating())
                .categories(categories)
                .streaming(streamings)
                .releaseDate(movie.getReleaseDate())
                .createdAt(movie.getCreatedAt())
                .updatedAt(movie.getUpdatedAt())
                .build();
    }
}
