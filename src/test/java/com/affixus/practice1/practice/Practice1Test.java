package com.affixus.practice1.practice;

import java.util.List;

import org.junit.jupiter.api.Test;

public class Practice1Test {

    @Test
    void test1() {
        // IO.println("Hello World");
        System.out.println("Hello World");
    }

    @Test
    void test2() {
        int a = 10;
        int b = 20;
        int c = a + b;
        System.out.println("Sum of " + a + " and " + b + " is: " + c);
    }

    @Test
    void test3() {
        var list = List.of(1, 2, 3, 4, 5);
        System.out.println("List: " + list);
    }


    @Test
    void test4() {
        var list = List.of("Java", "Python", "C++", "JavaScript");

        for (int i=0; i<list.size(); i++) {
            var item = list.get(i);
            System.out.println("Item at index " + i + " is: " + item);
        }
    }


    @Test
    void test5() {
        var list = List.of("Java", "Python", "C++", "JavaScript");

        for (var item : list) {
            System.out.println("Item is: " + item);
        }
    }


    @Test
    void test6() {
        var list = List.of("Java", "Python", "C++", "JavaScript");

        list.forEach((item ) -> System.out.println(item));
    }


    @Test
    void test7() {
        var list = List.of("Java", "Python", "C++", "JavaScript");

        List<String> list2 = list.stream()
            .filter(item -> item.length() > 4)
            .map((item) -> item.toUpperCase())
            .sorted()
            .toList();
        System.out.println("Filtered List: " + list2);
    }
}
