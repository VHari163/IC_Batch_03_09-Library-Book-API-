package com.example.Project.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class OnlineFoodOrderingAPI {
    @GetMapping("/food")
    public String Foods() {
        return "Displayed All Products...!";
    }

    @GetMapping("/food/{id}")
    public String foodbyid(@PathVariable int id) {
        return " Food Id : " + id;
    }

    @GetMapping("/food/category")
    public String getMethodName(@RequestParam String param) {
        return "Categories in foods : "+param;
    }

    @PostMapping("/food")
    public String addfooditem(@RequestBody String entity) {

        return "Food Added Successfully: "+entity;
    }

    @PutMapping("food/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {
        
        return "Food Id :" + id+
                "Successful :"+ entity;
    }

    @DeleteMapping("/food/{id}")
    public String deletefood(@PathVariable int id){
        return "Deleted Food Id :"+id;
    }

}
