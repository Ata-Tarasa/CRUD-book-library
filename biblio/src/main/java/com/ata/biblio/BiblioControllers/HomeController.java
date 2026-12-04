package com.ata.biblio.BiblioControllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller 
public class HomeController {
    @GetMapping("api/signup")
    public String getSignup(){
        return "signup";
    }
    @GetMapping("api/login")
    public String getLogin(){
        return "login";
    }
    
}
