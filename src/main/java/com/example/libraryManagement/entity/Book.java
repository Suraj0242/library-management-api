package com.example.libraryManagement.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private  int id ;
    private  String author;
    private  String bookName;

    public  Book(){

    }

    // setters

    public void setId(int id ){
        this.id = id;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public  void setBookName(String bookName){
        this.bookName = bookName;
    }

    //getters

    public int getId(){
        return id;
    }

    public String getAuthor (){
        return author;
    }

    public  String getBookName (){
        return  bookName;
    }

}
