package com.affixus.practice1.service1;

import java.util.List;
import org.springframework.stereotype.Service;

import com.affixus.practice1.modal1.City;

@Service
public class CityService {
    
    public City getCityById(int id) {
        var city = new City(id, "kharghar", "MH", "IN");
        return city;
    }


    public List<City> getCityList() {
        var city1 = new City(1, "kharghar", "MH", "IN");
        var city2 = new City(2, "panvel", "MH", "IN");
        var city3 = new City(3, "thane", "MH", "IN");
        var city4 = new City(4, "mumbai", "MH", "IN");
        var city5 = new City(5, "pune", "MH", "IN");
        
        return List.of(city1, city2, city3, city4, city5);
    }

}
