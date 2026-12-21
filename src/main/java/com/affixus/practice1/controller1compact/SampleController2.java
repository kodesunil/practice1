package com.affixus.practice1.controller1compact;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample2")
public class SampleController2 {
    // Property based dependency injection
    @Autowired
    private SampleService21 sampleService21;
    
    @Autowired
    private SampleService22 sampleService22;


    @GetMapping("/data2")
    public Map<String, String> getSampleData2() {
        var data1 = sampleService21.getSampleData();
        var data2 = sampleService22.getSampleData();

        return Map.of(
            "data1", data1,
            "data2", data2
        );
    }
}




@Service
class SampleService21 {
    public String getSampleData() {
        return "Sample Data from SampleService21";
    }
}

@Service
class SampleService22 {
    public String getSampleData() {
        return "Sample Data from SampleService22";
    }
}