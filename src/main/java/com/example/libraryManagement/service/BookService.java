package com.example.libraryManagement.service;

import com.example.libraryManagement.entity.Book;
import com.example.libraryManagement.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

//    public BookService (){
//
//    }

    // functionalities or services

    public Book addBook (Book book){
        return bookRepository.save(book);
    }

    public Optional<Book> getBookById (int id ){
        return bookRepository.findById(id);
    }

    public void deleteById(int id ){
        bookRepository.deleteById(id);

    }
public List<Book>getAllBooks(){
        return bookRepository.findAll();
}
}
