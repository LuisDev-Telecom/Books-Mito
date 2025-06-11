package com.mitocode.mitobooks.repository;

import com.mitocode.mitobooks.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book,Integer> {

    //Book getBookById(int id);

}
