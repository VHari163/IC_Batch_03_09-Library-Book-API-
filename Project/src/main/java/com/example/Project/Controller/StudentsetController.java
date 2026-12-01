package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController 
@RequestMapping("/student")
public class StudentsetController {
    @GetMapping("/{id}")
    public String getMethodName(@PathVariable int id) {
        
        return "Student ID : "+id;
    }
    

}
