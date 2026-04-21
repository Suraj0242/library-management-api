package com.example.libraryManagement.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


@Entity
@Table(name = "books")

public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private  Integer id ;

    private  String bookName;
    private  String authorName;
    private String categoryName;


    @OneToMany(mappedBy = "book")
    @JsonIgnore
    private  List<Loan>loans;


    @ManyToMany
    @JoinTable(
            name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors;

    // 🔥 FIX 2: Book → Category (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // setters


}
