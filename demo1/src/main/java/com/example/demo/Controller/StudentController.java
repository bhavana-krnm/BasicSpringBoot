package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StudentController {
    @GetMapping("/hello/{msg}")
    public String calling(@PathVariable String msg){
        return msg;
    }
    
    @PutMapping("/name/{name}")
    public String display(@PathVariable String name){
        return name;
    }

    @PostMapping("/leapyear/{year}")
    public int leapyear(@PathVariable int year){
        return year;
    }

    @DeleteMapping("/delete/{del}")
    public String call(@PathVariable String del){
        return del;
    }

}
