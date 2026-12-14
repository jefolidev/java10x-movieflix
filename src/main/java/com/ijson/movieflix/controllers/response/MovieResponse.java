package com.ijson.movieflix.controllers.response;

import com.fasterxml.jackson.annotation.JsonFormat;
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

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        LocalDate releaseDate,
        List<CategoryResponse> categories,
        List<StreamingResponse> streaming,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
