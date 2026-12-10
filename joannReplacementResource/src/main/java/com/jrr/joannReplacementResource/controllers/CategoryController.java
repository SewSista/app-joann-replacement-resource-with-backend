package com.jrr.joannReplacementResource.controllers;

import com.jrr.joannReplacementResource.dto.CategoryDTO;
import com.jrr.joannReplacementResource.models.Category;
import com.jrr.joannReplacementResource.repositories.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    CategoryRepository categoryRepository;

    @GetMapping("")
    public ResponseEntity<?> getAllCategories() {
        List<Category> allCategories = categoryRepository.findAll();
        return new ResponseEntity<>(allCategories, HttpStatus.OK);
    }

    @GetMapping(value="/details/{categoryId}", produces=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getCategoryById(@PathVariable int categoryId) throws NoResourceFoundException {
        Category category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) {
            String path = "/api/categories/details/" + categoryId;
            throw new NoResourceFoundException(HttpMethod.GET, "/api/categories", "/details/" + categoryId); //custom handler
        } else {
            return new ResponseEntity<>(category, HttpStatus.OK);
        }
    }

    @PostMapping(value="/add", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addNewCategory(@Valid @RequestBody CategoryDTO categoryData) {
        Category category = new Category(categoryData.getCategory());
        categoryRepository.save(category);
        return new ResponseEntity<>(category, HttpStatus.CREATED);
    }

    @PutMapping(value="/update/{storeId}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateCategory(@PathVariable int categoryId, @Valid @RequestBody CategoryDTO categoryData) {

        return categoryRepository.findById(categoryId)
            .map(category -> {
               category.setCategory(categoryData.getCategory());
               Category saved = categoryRepository.save(category);
               return ResponseEntity.ok(category);
            })
            .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping (value="/delete/{categoryId}")
    public ResponseEntity<?> deleteCategory(@PathVariable int categoryId) throws NoResourceFoundException {
        Category category = categoryRepository.findById(categoryId).orElse(null);
        if (category == null) {
            String path = "/api/categories/delete/" + categoryId;
            throw new NoResourceFoundException(HttpMethod.DELETE, "/api/categories", "/delete/" + categoryId); //custom handler
        } else {
            categoryRepository.deleteById(categoryId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

}
