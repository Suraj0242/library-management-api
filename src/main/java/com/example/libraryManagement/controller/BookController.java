package com.example.libraryManagement.controller;

import com.example.libraryManagement.entity.Book;
import com.example.libraryManagement.exception.BookNotFoundException;
import com.example.libraryManagement.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }



    @PostMapping
    public Book addBook(@RequestBody Book book){
        return  bookService.addBook(book);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id){
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(()->new BookNotFoundException("Book with id:  " + id  + " not found"));
    }

    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable int id){
         bookService.deleteById( id);
    }




}
