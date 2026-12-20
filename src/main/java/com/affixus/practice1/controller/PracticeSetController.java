package com.affixus.practice1.controller;

import java.util.HashSet;
import java.util.Set;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/set")
public class PracticeSetController {

    @GetMapping("/hello1")
    public Set<String> helloWorld() {
        Set<String> set = Set.of("delhi", "calcutta", "chennai", "mumbai");    
        return set;
    }

    @GetMapping("/hello2")
    public Set<String> helloWorld2() {
        var set = Set.of("delhi", "calcutta", "chennai",  "mumbai");    
        return set;
    }

    @GetMapping("/hello3")
    public Set<String> helloWorld3() {
        // var set = new HashSet<String>();
        Set<String> set = new HashSet<>();
        set.add("delhi");
        set.add("delhi");
        set.add("calcutta");
        set.add("chennai");
        set.add("mumbai");
        return set;
    }

}
