package com.mitocode.mitobooks.repository;

import com.mitocode.mitobooks.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category,Integer> {
}
