package com.affixus.practice1.controller2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/service1")
public class ServiceIntegrationController1 {

    @Value("${service1.baseurl}")
    private String serviceBaseUrl;

    @GetMapping
    public String hello() {
        return  serviceBaseUrl;
    }


    @GetMapping("/posts/{id}")
    public Posts getPostById(@PathVariable String id) {
        RestClient restClient = RestClient.create();

        return restClient.get()
                .uri(serviceBaseUrl + "/posts/" + id)
                .retrieve()
                .body(Posts.class);
    }


}


record Posts(int id, int userId, String title, String body) {}
