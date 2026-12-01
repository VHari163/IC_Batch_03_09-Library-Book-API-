package com.example.Project.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class ProductManagementController {

    @GetMapping("/products")
    public String Display() {
        return "All Products";
    }

    @GetMapping("/products/{id}")   
    public String searchID(@PathVariable int id) {
        return "Student ID : " + id ;
    }   

    @PostMapping("/products")
    public String ADDProduct(@RequestBody String product) {
        return "Product Added..!" + product;
    }

    @PutMapping("/products/{id}")
    public String Update(@PathVariable int id) {
        return "Updated ID : " + id;
    }

    @DeleteMapping("/products/{id}")
    public String Delete(@PathVariable int id) {
        return "Delete student ID....!";
    }
}
