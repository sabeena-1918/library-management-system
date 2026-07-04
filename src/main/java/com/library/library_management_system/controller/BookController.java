package com.library.library_management_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.library.library_management_system.dto.BookRequest;
import com.library.library_management_system.entity.Book;
import com.library.library_management_system.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book addBook(@jakarta.validation.Valid @RequestBody BookRequest request) {
        return bookService.saveBook(request);
    }
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,
                       @RequestBody BookRequest request) {

    return bookService.updateBook(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {

    bookService.deleteBook(id);

    return "Book deleted successfully";
    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String title) {

    return bookService.searchBooks(title);
    }
    @PutMapping("/{id}/borrow")
    public Book borrowBook(@PathVariable Long id) {

    return bookService.borrowBook(id);
    }

    @PutMapping("/{id}/return")
    public Book returnBook(@PathVariable Long id) {

    return bookService.returnBook(id);
    }
}
