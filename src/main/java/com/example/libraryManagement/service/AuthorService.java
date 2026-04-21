package com.example.libraryManagement.service;

import com.example.libraryManagement.entity.Author;
import com.example.libraryManagement.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthorService
{

    private AuthorRepository authorRepository ;

    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    public Author createAuthor(Author author){
        return  authorRepository.save(author);
    }

    public Optional<Author> getAuthorById(Long id){
        return authorRepository.findById(id);
    }
}
