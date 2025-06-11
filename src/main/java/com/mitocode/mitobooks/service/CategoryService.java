package com.mitocode.mitobooks.service;

import com.mitocode.mitobooks.model.Category;

import java.util.List;

public interface CategoryService {
    Category save(Category category);
    Category update(Integer id, Category category);
    List<Category> findAll();
    Category findById(Integer id);
    void delete(Integer id);
}
