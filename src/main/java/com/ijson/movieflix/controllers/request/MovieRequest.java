package com.ijson.movieflix.controllers.request;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Streaming;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(
        String title,
        String description,
        Double rating,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        LocalDate releaseDate,
        List<Long> streaming,
        List<Long> categories
) {}
