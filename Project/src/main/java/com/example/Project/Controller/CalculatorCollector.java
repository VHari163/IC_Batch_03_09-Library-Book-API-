package com.example.Project.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController 
@RequestMapping ("/calculator")
public class CalculatorCollector {
    
    @GetMapping("/add")
    public String ADD(@RequestParam("a") int a,
                        @RequestParam("b") int b ){
        return "Sum = "+(a+b);
    }

    @GetMapping("/multiply")
    public String Multiply(@RequestParam("a") int a, @RequestParam("b") int b) {
        return "Multiplyed = "+(a*b);
    }
    
}
