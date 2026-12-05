package com.ata.biblio.BiblioControllers;

import org.springframework.web.bind.annotation.RestController;

import com.ata.biblio.UserPack.User;
import com.ata.biblio.UserPack.UserRepository;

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

    @PostMapping(value = "/api/signup", consumes = "application/json")
    public User createUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getpassword()));
        return repository.save(user);
    }

    
}
