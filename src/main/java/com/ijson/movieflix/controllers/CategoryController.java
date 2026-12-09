package com.ijson.movieflix.controllers;

import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping()
    public List<Category> findManyCategories() {
         return categoryService.findAll();
    };

    @PostMapping()
    public Category create(@RequestBody Category category) {
        return categoryService.create(category);
    }
}
