package com.affixus.practice1.controller1compact;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/sample6")
public class SampleController6 {
    
    @GetMapping("/hello")
    public ResponseEntity<String> sayHello(@RequestParam int id) {

        if (id == 2) {
            throw new RuntimeException("Sayhello;  Runtime exception");
        }

        var result = "Hello World";
        return ResponseEntity.ok(result);
    }



    @PostMapping("/createUser")
    public ResponseEntity<SampleUser6> createUser(@Valid @RequestBody SampleUser6 user) {
        var email = user.email().toLowerCase().trim();
        var name = user.name().toLowerCase().trim();
        
        var user1 = new SampleUser6(user.id(), name, email);
        return ResponseEntity.ok(user1);
    }

}

record SampleUser6(
    int id, 

    @NotBlank(message = "Name cannot be blank")
    String name,
    
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    String email) {}
