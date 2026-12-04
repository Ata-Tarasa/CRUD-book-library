package com.ata.biblio.BookPack;
import jakarta.persistence.*;
@Entity 
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private long bookId;
    @Column (nullable = false, length = 512)
    private String title;
    @Column (nullable = false, length = 512)
    private String author;
    @Column (unique = true, nullable = false, length = 512)
    private String ISBN;
    @Column (nullable = false, length = 512)
    private String genre;
    private int year;
}
