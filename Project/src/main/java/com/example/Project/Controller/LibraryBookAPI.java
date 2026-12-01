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
public class LibraryBookAPI {
    @GetMapping("/books")
    public String books() {
        return "Displayed All Books...!";
    }

    @GetMapping("/books/{id}")
    public String bookbyid(@PathVariable int id) {
        return " Book Id : " + id;
    }

    @GetMapping("/books/category")
    public String requestbyathor(@RequestParam String param) {
        return "Author in books : "+param;
    }

    @PostMapping("/books")
    public String addfooditem(@RequestBody String entity) {

        return "Book Added Successfully: "+entity;
    }

    @PutMapping("/books/{id}")
    public String putMethodName(@PathVariable int id, @RequestBody String entity) {
        
        return "Book Id :" + id+
                "Update Successful :"+ entity;
    }

    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable int id){
        return "Deleted Food Id :"+id;
    }

}
