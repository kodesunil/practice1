package com.affixus.practice1.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.affixus.practice1.modal.Person;

@RestController
@RequestMapping("/person")
public class PersonController {
    
    @GetMapping("/p1")
    public Person getPerson() {
        // Person person1 = new Person(1, "sunil", 30);
        var person1 = new Person(1, "sunil", 30);
        return person1;
    }


    @GetMapping("/p2")
    public List<Person> getPerson1() {
        var person1 = new Person(1, "sunil", 30);
        var person2 = new Person(2, "kumar", 25);
        var person3 = new Person(3, "john", 35);
        return List.of(person1, person2, person3);
    }


    @GetMapping("/p3")
    public List<Person> getPerson2() {
        var person1 = new Person(1, "sunil", 30);
        var person2 = new Person(2, "kumar", 25);
        var person3 = new Person(3, "john", 35);
        
        
        var list = new ArrayList<Person>();
        list.add(person1);
        list.add(person2);
        list.add(person3);
        return list;
    }


    @GetMapping("/p4")
    public Map<String, Person> getPerson2Map() {
        var person1 = new Person(1, "sunil", 30);
        var person2 = new Person(2, "santosh", 25);
        var person3 = new Person(3, "shivam", 35);
        
        var map = Map.of(
            "person1", person1,
            "person2", person2,
            "person3", person3
        );
        return map;
    }


    @GetMapping("/p5")
    public Map<String, Person> getPerson5Map() {
        var person1 = new Person(1, "sunil", 30);
        var person2 = new Person(2, "santosh", 25);
        var person3 = new Person(3, "shivam", 35);
        
        var map = new HashMap<String, Person>();
        map.put("sunil", person1);
        map.put("santosh", person2);
        map.put("shivam", person3);
        return map;
    }

}
