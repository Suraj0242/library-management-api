package com.example.libraryManagement.entity;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name= "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String username;
    private String email;
@OneToMany(mappedBy = "user")
private List<Loan>loans;


    public User() {
    }

    public void  setId(long id){
      this.id = id;
    }
    public  long getId(){
        return id;
    }

    public void setUsername(String username){
        this.username = username;
    }
    public String  getUsername (){
        return username;
    }

    public  void setEmail (String email){
        this.email = email;
    }
    public  String getEmail(){
        return email;
    }
}
