package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class Product {
    
    @GetMapping("/product/search")
    public String sendproduct(@RequestParam("name") String name) {
        return name;
    }
    
}
