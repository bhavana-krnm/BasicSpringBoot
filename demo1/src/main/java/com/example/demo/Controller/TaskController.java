package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController 
@RequestMapping ("/api")
public class TaskController {
    
    @PostMapping("/students/{name}")
    public String add(@PathVariable String name) {
        return name;
    }

    @GetMapping("/student/{retrieve}")
    public String retrieve(@PathVariable String retrieve) {
        return retrieve;
    }

    @GetMapping("/students/{id}")
    public int id(@PathVariable int id) {
        return id;
    }

    @PutMapping("/students/{id}")
    public int update(@PathVariable int id) {
        return id;
    }

    @DeleteMapping("/students/{id}")
    public int delete(@PathVariable int id) {
        return id;
    }
    
}
