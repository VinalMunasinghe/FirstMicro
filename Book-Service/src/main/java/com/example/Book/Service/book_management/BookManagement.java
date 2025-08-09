package com.example.Book.Service.book_management;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "books")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookManagement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(unique = true, nullable = false, length = 20)
    private String isbn;

    @Column(name = "author_id")
    private String author;

    @Column(name = "published_at")
    private LocalDate publishedAt;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "category_id")
    private String category;

    @Column(nullable = false)
    private Integer stock;


}
