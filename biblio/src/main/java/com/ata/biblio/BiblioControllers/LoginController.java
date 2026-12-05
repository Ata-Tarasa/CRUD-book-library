package com.ata.biblio.BiblioControllers;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ata.biblio.Security.TokenService;

@RestController
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final TokenService jwtService;

    LoginController(AuthenticationManager authenticationManager, TokenService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    record LoginRequest(String username, String password) {}

    @PostMapping("/api/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        return Map.of("token", jwtService.generateToken(request.username()));
    }
}
