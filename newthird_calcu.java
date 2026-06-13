package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class newthird_calcu {
    @GetMapping("/{num1}/{num2}/calc/add")
    public int disp_ad(@PathVariable int num1, @PathVariable int num2){
        return (num1+num2);
    }
    @GetMapping("/{num1}/{num2}/calc/sub")
    public int disp_sub(@PathVariable int num1, @PathVariable int num2){
        return (num1-num2);
    }
    @GetMapping("/{num1}/{num2}/calc/mul")
    public int displ_mul(@PathVariable int num1, @PathVariable int num2){
        return (num1*num2);
    }
    @GetMapping("/{num1}/{num2}/calc/divi")
    public int displ_di(@PathVariable int num1, @PathVariable int num2){
        return (num1/num2);
    }
    @GetMapping("/{num1}/{num2}/calc/modu")
    public int displ_mo(@PathVariable int num1, @PathVariable int num2){
        return (num1%num2);
    }
}
