package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class oddeven {
    @GetMapping("/add/{num1}/{num2}")
    public String display(@PathVariable int num1, @PathVariable int num2){
        int res = num1+num2;
        if(res % 2 == 0)
            return "Even";
        else
            return "Odd";
    }
}
