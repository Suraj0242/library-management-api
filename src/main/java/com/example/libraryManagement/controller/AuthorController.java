package com.example.libraryManagement.controller;

import com.example.libraryManagement.entity.Author;
import com.example.libraryManagement.exception.AuthorNotFoundException;
import com.example.libraryManagement.service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService ;

    AuthorController(AuthorService authorService){
        this.authorService = authorService ;
    }

    @PostMapping
    public Author createAuthor(@RequestBody Author author){
        return authorService.createAuthor(author);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Author>getAuthorById (@PathVariable Long id){
        return authorService.getAuthorById(id).map(ResponseEntity::ok).
                orElseThrow(()->new AuthorNotFoundException("Author wiht id :  "+ id + " not found"));
    }
}
