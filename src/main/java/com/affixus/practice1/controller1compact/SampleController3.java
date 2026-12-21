package com.affixus.practice1.controller1compact;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sample3")
@RequiredArgsConstructor
public class SampleController3 {
    private final SampleService31 sampleService31;
    private final SampleService32 sampleService32;

    @GetMapping("/data3")
    public Map<String, String> getSampleData3() {   
        var data1 = sampleService31.getSampleData();
        var data2 = sampleService32.getSampleData();

        return Map.of(
            "data1", data1,
            "data2", data2
        );
    }
}

@Service
class SampleService31 {
    public String getSampleData() {
        return "Sample Data from SampleService31";
    }
}


@Service
class SampleService32 {
    public String getSampleData() {
        return "Sample Data from SampleService32";
    }
}