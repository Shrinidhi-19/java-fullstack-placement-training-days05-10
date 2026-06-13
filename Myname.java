package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Myname {
    @GetMapping("/new/{name}")
    public String sayMy(@PathVariable String name){
        String newname = name.toLowerCase();
        if (newname.equals("shrinidhi"))
            return "My name";
        else
            return "I dont know";
    }
}
