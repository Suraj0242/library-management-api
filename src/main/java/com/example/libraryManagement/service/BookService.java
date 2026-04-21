package com.example.libraryManagement.service;

import com.example.libraryManagement.entity.Author;
import com.example.libraryManagement.entity.Book;
import com.example.libraryManagement.entity.Category;
import com.example.libraryManagement.repository.AuthorRepository;
import com.example.libraryManagement.repository.BookRepository;
import com.example.libraryManagement.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;

    public BookService(
            BookRepository bookRepository,
            AuthorRepository authorRepository,
            CategoryRepository categoryRepository
    )
    {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
    }


    // functionalities or services

    public Book addBook (Book book , List <Long> authorId,Long categoryId ){

        List <Author> authors = authorRepository.findAllById(authorId);

        Category category = categoryRepository.findById(categoryId).orElseThrow(()-> new RuntimeException("Categroy Not Found"));
        book.setAuthors(authors);
        book.setCategory(category);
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
