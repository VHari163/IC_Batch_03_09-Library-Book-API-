package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController 
@RequestMapping ("/college")
public class CollegeController {

    @GetMapping
    public String College(){
        String college = "Mother Theresa Institute of Engineering....!";
        return college;
    }

    @GetMapping("/department")
    public String Department() {
        String dep = "Data Science...!";
        return dep;
    }

    @GetMapping("/course")
    public String course() {
        String course = "Data Science Course....!";
        return course;
    }
    
    
}
