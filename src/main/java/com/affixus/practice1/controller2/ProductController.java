package com.affixus.practice1.controller2;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    
    

}



record Product(
    String name,
    double price,
    String description
) {}
