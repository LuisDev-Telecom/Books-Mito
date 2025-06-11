package com.mitocode.mitobooks.controller;

import com.mitocode.mitobooks.model.Category;
import com.mitocode.mitobooks.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService service;

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategorys() {
        List<Category> list =  service.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategory(@PathVariable("id") Integer id) {
        Category category =  service.findById(id);
        return ResponseEntity.ok(category);
    }

    @PostMapping
    public ResponseEntity<Category> saveCategory(@RequestBody Category category) {
        Category newbook =  service.save(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(newbook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@RequestBody Category category, @PathVariable("id") Integer id) {
        Category newbook =  service.update(id, category);
        return ResponseEntity.ok(newbook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("id") Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping
    public Category getCategory() {
        //service = new CategoryServiceImpl();
        return service.validAndReturn(0);
    }*/

}
