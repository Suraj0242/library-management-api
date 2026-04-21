package com.example.libraryManagement.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;


@ControllerAdvice
public class GlobalExceptionHandler {

private  static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

        @ExceptionHandler(UserNotFoundException.class)
   public  ResponseEntity<Map<String , String>> handleUserNotFound(UserNotFoundException ex){
            logger.error("User Not Found:{}",ex.getMessage());
            Map<String, String> error = new HashMap<>();
            error.put("error", "User Not Found");
            error.put("message", ex.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(error);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public  ResponseEntity<Map<String , String>> handleBookNotFound(BookNotFoundException ex){
            logger.error("Book Not Found : {}",ex.getMessage());
            Map<String,String> error = new HashMap<>();
            error.put("error","Book Not Found");
            error.put("message",ex.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<Map<String,String>>handlesAuthorNotFound(AuthorNotFoundException ex){
            logger.error("Author Not Found : {}",ex.getMessage());
            Map<String,String >error = new HashMap<>();
            error.put("error","Author Not Found");
            error.put("message",ex.getMessage());

            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<Map<String,String >> handlesCategoryNotFound(CategoryNotFoundException ex){
            logger.error("Category Not Found : {}",ex.getMessage());
            Map<String,String> error = new HashMap<>();
            error.put("error","Author Not Found");
            error.put("message",ex.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    @ExceptionHandler(LoanNotFoundException.class)
    public  ResponseEntity<Map<String, String >> handlesLoanNotFound(LoanNotFoundException ex){
            logger.error("Loan Not Found: {}",ex.getMessage());
            Map<String,String >error = new HashMap<>();
            error.put("error","Loan Not Found");
            error.put("message",ex.getMessage());

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);


    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>>handleGeneralException(Exception ex){
        logger.error("Unexpected Error Occured:{}",ex.getMessage());
        Map<String ,String>error = new HashMap<>();
        error.put("error","Internal Server Error");
        error.put("message" , "Something went Wrong try again later");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }


}
