package com.affixus.practice1.controller2;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<Product>  getById(@PathVariable int id) {
        var product = productService.getById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        var list =  productService.getAll();
        return ResponseEntity.ok(list);
    }


    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        var result =  productService.create(product);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable int id, @RequestBody Product product) {
        var result = productService.update(id, product);
        return  ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(int id) {
        var result = productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

@Service
@RequiredArgsConstructor
class ProductService{
    private final ProductRepository productRepository;

    public Product getById(int id) {
        // var product = new Product(1, "apple", "desc", 100.0);

        var product = productRepository.findById(id);
        return product.orElseThrow();
    }

    public List<Product> getAll() {
        // var list = new ArrayList<Product>();
        // list.add(new Product(1, "apple", "desc", 100.0));
        // list.add(new Product(2, "orange", "desc", 200.0));

        var list = productRepository.findAll();
        return list;
    }

    public  Product create(Product product) {
        productRepository.save(product);
        return product;
    }

    public Product update(int id, Product product) {
        return product;
    }

    public boolean delete(int id) {
        return true;
    }
}


@Repository
interface ProductRepository extends JpaRepository<Product,Integer> {}



@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String description;
    private double price;
}
