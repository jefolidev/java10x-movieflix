package com.ijson.movieflix.controllers.request;


import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.entities.Streaming;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(
        String title,
        String description,
        Double rating,
        LocalDate releaseDate,
        List<Long> streaming,
        List<Long> categories
) {}
