package com.ijson.movieflix.controllers.response;

import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Streaming;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Builder
public record MovieResponse(
        Long id,
        String title,
        String description,
        Double rating,
        LocalDate releaseDate,
        List<CategoryResponse> categories,
        List<StreamingResponse> streaming,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
