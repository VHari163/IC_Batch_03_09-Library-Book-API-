package com.example.Project.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
@RequestMapping("/students")
public class StudentManagementController {
    
    @GetMapping
    public String Display(){
        return "All students Displayed..!";
    }

    @GetMapping("/{id}")
    public String getMethodName(@PathVariable int id) {
        return "Student = "+id;
    }

    @PostMapping
    public String postMethodName(@RequestBody String entity) {
        
        return entity+" \nPost Successfull";
    }

    @PutMapping("/{id}")
    public String putMethodName(@PathVariable int id ,@RequestBody String entity) {
        
        return entity +
            "Student ID : "+id;
    }

    @DeleteMapping("/{id}")
    public String deleteMethod(@PathVariable int id){
        return "deleted student ID :"+id+
        "Student  Deleted....!";
    }
    
    
}
