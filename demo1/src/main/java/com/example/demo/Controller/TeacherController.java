package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/teacher")
public class TeacherController {
    @PutMapping("/name")
    public String display(){
        return "Bhavana";
    }

    @PostMapping("/leapyear/{year}")
    public int leapyear(@PathVariable int year){
        return year;
    }
}
