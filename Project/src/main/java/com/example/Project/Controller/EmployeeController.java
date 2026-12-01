package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class EmployeeController {
    
    @GetMapping("/employee/{id}")
    public String getMethodName(@PathVariable int id, @RequestParam("department") String param) {
        
        return  "Employee ID :"+id +" \n Department : "+param ;
    }
    
}
