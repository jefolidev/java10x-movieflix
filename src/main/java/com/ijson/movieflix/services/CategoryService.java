package com.ijson.movieflix.services;

import com.ijson.movieflix.entities.Category;
import com.ijson.movieflix.repositories.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Category create(Category category) {
        return categoryRepository.save(category);
    };

    public List<Category> findAll() {
        return categoryRepository.findAll();
    };

    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    };

    public void delete(Long id) {
        Optional<Category> foundCategory = categoryRepository.findById(id);

        foundCategory.ifPresent(categoryRepository::delete);
    }

}
