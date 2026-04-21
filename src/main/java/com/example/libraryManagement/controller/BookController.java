package com.example.libraryManagement.controller;

import com.example.libraryManagement.dto.BookRequest;
import com.example.libraryManagement.entity.Book;
import com.example.libraryManagement.exception.BookNotFoundException;
import com.example.libraryManagement.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;



    public BookController(BookService bookService){
        this.bookService = bookService;
    }



    @PostMapping
    public Book addBook(@RequestBody BookRequest request) {

        Book book = new Book();
        book.setBookName(request.getBookName());

        return bookService.addBook(
                book,
                request.getAuthorIds(),
                request.getCategoryId()
        );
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
