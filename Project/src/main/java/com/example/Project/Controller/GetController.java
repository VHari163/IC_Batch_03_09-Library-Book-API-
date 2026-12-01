package com.example.Project.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController 
public class GetController {
    
    @GetMapping ("/welcome")
    public String welcome(){
        return "Welcome";
    }

    @GetMapping("/about")
    public String about() {
        String about = "Hi Iam V Hari. \nI am an FullStack Developer in the field of IT.";
        return about;
    }
    
}
