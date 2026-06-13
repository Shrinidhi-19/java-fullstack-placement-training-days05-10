package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
public class newfirst {
    @GetMapping("/hi/{name}")
    public String display(@PathVariable String name){
        return "Hi " + name;
    }
}

