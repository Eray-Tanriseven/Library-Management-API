package com.eray.library_api.controller;

import com.eray.library_api.entity.Book;
import com.eray.library_api.service.BookService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book create(@RequestBody @Valid Book book){
        return bookService.save(book);
    }

    @GetMapping
    public List<Book> getAll(){
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id){
        return bookService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        bookService.delete(id);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody @Valid Book book){
        return bookService.update(id, book);
    }

    @GetMapping("/search/author")
    public List<Book> findByAuthor(@RequestParam String author){
        return bookService.findByAuthor(author);
    }

    @GetMapping("/search/title")
    public List<Book> findByTitle(@RequestParam String title){
        return bookService.findByTitle(title);
    }

}
