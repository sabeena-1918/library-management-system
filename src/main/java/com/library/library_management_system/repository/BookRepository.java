package com.library.library_management_system.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.library_management_system.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByTitleContainingIgnoreCase(String title);

}
