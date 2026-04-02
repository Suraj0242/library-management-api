package com.example.libraryManagement.exception;

public class BookNotFoundException extends RuntimeException{
    public BookNotFoundException(String message)
    {
        super(message);
    }
}
