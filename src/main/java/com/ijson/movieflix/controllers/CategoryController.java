package com.ijson.movieflix.controllers;

import com.ijson.movieflix.controllers.request.CategoryRequest;
import com.ijson.movieflix.controllers.response.CategoryResponse;
import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.mapper.CategoryMapper;
import com.ijson.movieflix.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@RestController()
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping()
    public ResponseEntity<CategoryResponse>  create(@RequestBody CategoryRequest request) {
        Category category = CategoryMapper.toCategory(request);
        Category savedCategory = categoryService.create(category);

        return ResponseEntity
                .status(201)
                .body(CategoryMapper.toResponse(savedCategory));
    };

    @GetMapping()
    public ResponseEntity<List<CategoryResponse>> findManyCategories() {
        List<CategoryResponse> categories = categoryService.findAll()
                .stream()
                .map(CategoryMapper::toResponse)
                .toList();

        return ResponseEntity
                .ok()
                .body(categories);
    };

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> findById(@PathVariable Long id) {
        return categoryService
                .findById(id)
                .map(category -> ResponseEntity.ok(CategoryMapper.toResponse(category)))
                .orElse(ResponseEntity.notFound().build());
    };

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity
                .ok()
                .build();
    };
}
