package com.ata.biblio.UserPack;
import jakarta.persistence.*;
@Entity 
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;

    @Column (unique = true, nullable = false, length = 50)
    private String username;
    @Column (unique = true, nullable = false, length = 100)
    private String email;
    @Column (nullable = false, length = 255)
    private String password;
    @Column (nullable = false)
    private String role = "USER";
}
