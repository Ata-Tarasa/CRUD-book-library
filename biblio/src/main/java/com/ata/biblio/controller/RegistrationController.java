package com.ata.biblio.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ata.biblio.model.User;
import com.ata.biblio.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class RegistrationController {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    RegistrationController(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping(value = "/api/auth/register", consumes = "application/json")
    public User createUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getpassword()));
        return repository.save(user);
    }

    
}
