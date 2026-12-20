package com.affixus.practice1.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/map")
public class PracticeMapController {
    
    @GetMapping("/hello")
    public Map<String, String> helloWorld() {
        var map = Map.of("delhi", "delhi india", "calcutta", "calcutta india", "chennai", "chennai india", "mumbai", "mumbai india");    
        return map;
    }


    @GetMapping("/hello1")
    public Map<String, String> helloWorld1() {
        Map<String, String> map = Map.of("delhi", "delhi india", "calcutta", "calcutta india", "chennai", "chennai india", "mumbai", "mumbai india");    
        return map;
    }


    @GetMapping("/hello2")
    public Map<String, String> helloWorld2() {
        Map<String, String> map = new HashMap<>();
        map.put("delhi", "delhi india");
        map.put("calcutta", "calcutta india");
        map.put("chennai", "chennai india");
        map.put("mumbai", "mumbai india");
        map.put("mumbai", "mumbai india");
        return map;
    }
}
