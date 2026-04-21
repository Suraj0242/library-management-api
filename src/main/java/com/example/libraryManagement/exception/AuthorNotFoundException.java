package com.example.libraryManagement.exception;

import org.aspectj.bridge.IMessage;
import org.aspectj.bridge.Message;

public class AuthorNotFoundException extends RuntimeException{
    public AuthorNotFoundException(String message){
        super(message);
    }
}
