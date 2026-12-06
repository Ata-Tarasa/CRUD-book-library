package com.ata.biblio.model;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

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

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Book> books = new ArrayList<>();

    public List<Book> getBooks() { 
        return this.books; 
    }
    public long getUserId() { 
        return this.userId; 
    }

    public String getusername(){
        return this.username;
    }
    public String getpassword(){
        return this.password;
    }
    public String getEmail() { 
        return this.email; 
    }
    public String getRole() { 
        return this.role; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    public void setUsername(String username) { 
        this.username = username; 
    }
    public void setPassword(String password) { 
        this.password = password; 
    }
    public void setRole(String role) { 
        this.role = role; 
    }
}
