package com.ijson.movieflix.mapper;

import com.ijson.movieflix.controllers.request.CategoryRequest;
import com.ijson.movieflix.controllers.response.CategoryResponse;
import com.ijson.movieflix.entities.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {
    public static Category toCategory(CategoryRequest categoryRequest) {
        return Category
                .builder()
                .name(categoryRequest.name())
                .build();
    }

    public static CategoryResponse toResponse(Category category) {
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
