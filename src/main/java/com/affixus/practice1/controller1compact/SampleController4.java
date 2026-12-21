package com.affixus.practice1.controller1compact;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample4")
public class SampleController4 {

    @GetMapping("/message/{id}")
    public String getMessageById(@PathVariable String id) {
        var result = "This is a sample message from SampleController4! " + id;
        return result;
    }
    
    
    @GetMapping("/hello")
    public String hello(@RequestParam String username) {
        var resposne = "Good Morning, Mr." + username + "!";
        return resposne;
    }


    @GetMapping("/create")
    public String create(
        @RequestParam String username, 
        @RequestParam String age, 
        @RequestParam String city, 
        @RequestParam String state, 
        @RequestParam(required = false) String country
    ) {
        // Implementation for creating a new resource
        var result = "Created user: " + username + ", Age: " + age + ", City: " + city + ", State: " + state + ", Country: " + country;
        return result;
    }



    @PostMapping("/create")
    public String create1(
        @RequestParam String username, 
        @RequestParam String age, 
        @RequestParam String city, 
        @RequestParam String state, 
        @RequestParam(required = false) String country
    ) {
        // Implementation for creating a new resource
        var result = "Created user using POST: " + username + ", Age: " + age + ", City: " + city + ", State: " + state + ", Country: " + country;
        return result;
    }


    @PostMapping("/create2")
    public SampleUser create2(@RequestBody SampleUser user) {
        var result = "Created user using POST: " + user.username() + ", Age: " + user.age() + ", City: " + user.city() + ", State: " + user.state() + ", Country: " + user.country();

        var user1  = new SampleUser(
            user.username(),
            user.age(),
            user.city(),
            user.state(),
            user.country(),
            result
        );
        return user1;
    }


}


record SampleUser(
    String username,
    String age,
    String city,
    String state,
    String country,
    String message
) {}