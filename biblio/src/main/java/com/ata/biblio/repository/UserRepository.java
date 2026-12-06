package com.ata.biblio.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ata.biblio.model.User;
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String userName);
}
