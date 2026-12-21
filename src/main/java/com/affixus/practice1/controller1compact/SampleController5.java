package com.affixus.practice1.controller1compact;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample5")
public class SampleController5 {
    

    @GetMapping("/hello")
    public String sampleMethod() {
        var result =  "Hello from SampleController5!";
        return result;
    }


    @GetMapping("/hello1")
    public ResponseEntity<String> sampleMethod1() {
        var result =  "Hello1 from SampleController5!";
        return ResponseEntity.ok(result);
    }

    @GetMapping("/hello2")
    public ResponseEntity<String> sampleMethod2() {
        var result =  "Hello2 from SampleController5!";
        return new ResponseEntity<String>(result, HttpStatus.ACCEPTED);
    }
}





