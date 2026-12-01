package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController 
public class StudentController {

    @GetMapping("/student")
    public String Details() {
        String detail = "Student ID: 101\nName: Hari\nDepartment: CSE - Data Science";
        return detail;
    }
    

    @GetMapping("/student/name")
    public String Name() {
        String name = "Hari";
        return name;
    }

    @GetMapping("/student/department")
    public String Department() {
        String dep = "DATA SCIENCE..!";
        return dep;
    }
    

    
}
