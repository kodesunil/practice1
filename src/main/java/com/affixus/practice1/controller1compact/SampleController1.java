package com.affixus.practice1.controller1compact;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample1")
public class SampleController1 {
    private final SampleService1 sampleService1;
    private final SampleService2 sampleService2;

    // Constructor based dependency injection
    public SampleController1(SampleService1 sampleService1, SampleService2 sampleService2) {
        this.sampleService1 = sampleService1;
        this.sampleService2 = sampleService2;
    }

    @GetMapping("/data1")
    public Map<String, String> getSampleData1() {
        var data1 = sampleService1.getSampleData();
        var data2 = sampleService2.getSampleData();

        return Map.of(
            "data1", data1,
            "data2", data2
        );
    }
}



@Service
class SampleService1 {
    public String getSampleData() {
        return "Sample Data from SampleService1";
    }
}


@Service
class SampleService2 {
    public String getSampleData() {
        return "Sample Data from SampleService2";
    }
}

