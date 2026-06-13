package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class newsec_add1 {
    @GetMapping("/sum/{num1}/{num2}")
    public String display(@PathVariable int num1, @PathVariable int num2){
        return "Addition: " + (num1+num2);
    }
}
