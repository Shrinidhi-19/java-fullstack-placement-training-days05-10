package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class weather {
    @GetMapping("/climate/{num}")
    public String Climate(@PathVariable int num){
        if(num<0)
            return "Shivering";
        else if(num>=0 &&  num <= 15)
            return "chill";
        else if(num>15 && num <= 24)
            return "Happy";
        else if(num>24 && num <= 30)
            return "Towards hot";
        else if (num > 30 && num <= 32)
            return "Hotter";
        return "OMG";
    }
}
