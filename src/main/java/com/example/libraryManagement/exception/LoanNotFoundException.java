package com.example.libraryManagement.exception;

public class LoanNotFoundException extends RuntimeException{
    public LoanNotFoundException (String message){
        super(message);
    }
}
