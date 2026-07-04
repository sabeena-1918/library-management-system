package com.library.library_management_system.service.impl;


import java.util.List;

import org.springframework.stereotype.Service;

import com.library.library_management_system.entity.Author;
import com.library.library_management_system.repository.AuthorRepository;
import com.library.library_management_system.service.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Author saveAuthor(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }
}
