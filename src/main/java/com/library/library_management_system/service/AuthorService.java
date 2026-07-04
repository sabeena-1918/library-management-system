package com.library.library_management_system.service;

import com.library.library_management_system.entity.Author;
import java.util.List;

public interface AuthorService {

    Author saveAuthor(Author author);

    List<Author> getAllAuthors();

}
