package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController 
public class EmployeeManagement {
    
    @GetMapping("/employees")
    public String getallemployees() {
        return "All Employees";
    }

    @GetMapping("/employees/{id}")
    public String getdetailsbyid(@PathVariable int id) {
        return "Employee Id :"+id;
    }

    @PostMapping("/employees")
    public String postMethodName(@RequestBody String entity) {
        
        return entity;
    }

    @PutMapping("/employees/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {

        return "Updated id " +id 
        +"\n"+entity;
    }

    @DeleteMapping("/employees/{id}")
    public String delete(@PathVariable int id){
        return "Successuflly deleted the employee "+id;
    }   

    
    
    
}