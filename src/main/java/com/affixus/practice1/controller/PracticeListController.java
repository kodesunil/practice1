package com.affixus.practice1.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/second")
public class PracticeListController {
    
    @GetMapping("/hello")
    public List<String> helloWorld() {
        var list = List.of("delhi", "calcutta", "chennai", "mumbai");    
        return list;
    }

    @GetMapping("/hello2")
    public List<String> helloWorld2() {
        List<String> list = List.of("delhi", "calcutta", "chennai", "mumbai");    
        return list;
    }


    @GetMapping("/hello3")  
    public List<String> helloWorld3() {
        List<String> list = new ArrayList<>();  
        list.add("delhi");
        list.add("calcutta");   
        list.add("chennai");
        list.add("mumbai");
        
        return list;
    }

}
