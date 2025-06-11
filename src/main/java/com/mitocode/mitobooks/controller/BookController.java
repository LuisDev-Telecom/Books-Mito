package com.mitocode.mitobooks.controller;

import com.mitocode.mitobooks.model.Book;
import com.mitocode.mitobooks.service.BookService;
import com.mitocode.mitobooks.service.impl.BookServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> list =  service.findAll();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable("id") Integer id) {
        Book book =  service.findById(id);
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Book> saveBook(@RequestBody Book book) {
        Book newbook =  service.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(newbook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@RequestBody Book book, @PathVariable("id") Integer id) {
        Book newbook =  service.update(id, book);
        return ResponseEntity.ok(newbook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping
    public Book getBook() {
        //service = new BookServiceImpl();
        return service.validAndReturn(0);
    }*/

}
