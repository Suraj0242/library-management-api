package com.example.libraryManagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    private  Long id;
    private String name ;

    @ManyToMany(mappedBy = "authors")

    private List<Book> books;
}
