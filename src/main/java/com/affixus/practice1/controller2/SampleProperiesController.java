package com.affixus.practice1.controller2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample8")
public class SampleProperiesController {

    @Value("${key1}")
    private String key1;

    @Value("${myproject.name}")
    private String myprojectName;


    @GetMapping("/prop")
    public String sayHello() {
        var result = key1 + " " + myprojectName;
        return  result;
    }

}
