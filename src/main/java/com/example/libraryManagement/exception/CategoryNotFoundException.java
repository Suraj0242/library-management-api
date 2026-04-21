package com.example.libraryManagement.exception;

public class CategoryNotFoundException  extends RuntimeException{
    public CategoryNotFoundException (String message){
        super(message);
    }
}
