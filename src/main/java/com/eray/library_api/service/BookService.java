package com.eray.library_api.service;

import com.eray.library_api.entity.Book;
import jakarta.validation.Valid;

import java.util.List;

public interface BookService {

    Book save(Book book);

    List<Book> findAll();

    Book findById(Long id);

    void delete(Long id);

    Book update(Long id, Book book);

    List<Book> findByAuthor(String author);

    List<Book> findByTitle(String title);
}
