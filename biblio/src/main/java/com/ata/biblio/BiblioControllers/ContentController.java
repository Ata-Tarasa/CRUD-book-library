package com.ata.biblio.BiblioControllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class ContentController {
    @GetMapping("/api/signup")
    public String getSignup(){
        return "signup";
    }
    @GetMapping("/api/login")
    public String getLogin(){
        return "login";
    }
    @GetMapping("/api/home")
    public String getHome(){
        return "home";
    }
    @GetMapping("/")
    public String root() {
        return "redirect:/api/login";
    }
    
}
