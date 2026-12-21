package com.affixus.practice1.controller1;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.affixus.practice1.modal1.City;
import com.affixus.practice1.service1.CityService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/city")
@RequiredArgsConstructor
public class CityController {
    private final CityService cityService;

    @GetMapping("/getCityById")
    public City getCityById() {
        return cityService.getCityById(1);
    }


    @GetMapping("/getCityList")
    public List<City> getCityList() {   
        return cityService.getCityList();
    }
}
