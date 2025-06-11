package com.mitocode.mitobooks.service.impl;

import com.mitocode.mitobooks.model.Category;
import com.mitocode.mitobooks.repository.CategoryRepo;
import com.mitocode.mitobooks.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo repo;

    @Override
    public Category save(Category category) {
        return repo.save(category);
    }

    @Override
    public Category update(Integer id, Category category) {
        category.setIdCategory(id);
        return repo.save(category);
    }

    @Override
    public List<Category> findAll() {
        return repo.findAll();
    }

    @Override
    public Category findById(Integer id) {
        return repo.findById(id).orElse(new Category(999,"NO CATEGORY FOUND"));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    /*@Override
    public Category validAndReturn(int id) {
        //repo = new CategoryRepoImpl();
        if(id> 0){
            return repo.getCategoryById(id);
        }
        else {
            return new Category(0,"NO TITLE",true);
        }
    }*/
}
