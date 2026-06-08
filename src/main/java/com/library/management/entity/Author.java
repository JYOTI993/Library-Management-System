package com.library.management.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="author")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)

    private Long id;

    private String name;

    private String email;

    @OneToMany(mappedBy = "author")
    private List<Book> books;




}
