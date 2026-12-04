package com.ata.biblio.BiblioControllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller 
public class HomeController {
    @GetMapping("/api/")
    public String getHome(){
        return "home";
    }
    
}
