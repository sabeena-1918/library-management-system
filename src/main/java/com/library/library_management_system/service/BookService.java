package com.library.library_management_system.service;

import java.util.List;

import com.library.library_management_system.dto.BookRequest;
import com.library.library_management_system.entity.Book;

public interface BookService {

    Book saveBook(BookRequest request);

    List<Book> getAllBooks();
    
    Book updateBook(Long id, BookRequest request);

    void deleteBook(Long id);

    List<Book> searchBooks(String title);

    Book borrowBook(Long id);

    Book returnBook(Long id);
}