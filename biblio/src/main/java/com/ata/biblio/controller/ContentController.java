package com.ata.biblio.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class ContentController {
    @GetMapping("/api/auth/register")
    public String getSignup(){
        return "signup";
    }
    @GetMapping("/api/auth/login")
    public String getLogin(){
        return "login";
    }
    @GetMapping("/api/home")
    public String getHome(){
        return "home";
    }
    @GetMapping("/")
    public String root() {
        return "redirect:/api/auth/login";
    }
    
}
