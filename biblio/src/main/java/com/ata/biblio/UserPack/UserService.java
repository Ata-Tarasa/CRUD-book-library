package com.ata.biblio.UserPack;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service 
public class UserService implements UserDetailsService{

    private final UserRepository repository;

    UserService (UserRepository repository) {
        this.repository = repository;
    }

    @Override 
    public UserDetails loadUserByUsername (String userName) throws UsernameNotFoundException{
        Optional<User> user = repository.findByUsername(userName);
        if (user.isPresent()) {
            var userObj = user.get();
            return org.springframework.security.core.userdetails.User.builder()
                .username(userObj.getusername())
                .password(userObj.getpassword())
                .build();
        } else{
            throw new UsernameNotFoundException(userName);
        }
    }

}
