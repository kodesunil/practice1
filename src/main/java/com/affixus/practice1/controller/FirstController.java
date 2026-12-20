package com.affixus.practice1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/first")
public class FirstController {

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello, World!";
    }

    @PostMapping("/hello")
    public String helloWorld2() {
        return "Hello, World 2!";
    }

    @GetMapping("/hello3")
    public String helloWorld3() {
        var amount = 10.0;
        double tax = 0.1;
        return "Hello, World 3!" + amount  + " Tax: " + tax;
    }


    @GetMapping("/hello4")  
    public String helloWorld4() {
        int amount = 10;
        long salary = 100000L;
        
        float percentage = 0.5f;
        double tax = 0.1;
        

        return "Hello, World 4!" + amount + " Salary: " + salary + " Percentage: " + percentage + " Tax: " + tax;
    }

    @GetMapping("/hello5")
    public String helloWorld5() {
        var amount = 10;
        var salary = 100000L;
        var percentage = 0.5f;  
        var tax = 0.1;

        return "Hello, World 5!" + amount + " Salary: " + salary + " Percentage: " + percentage + " Tax: " + tax;
    }

}
