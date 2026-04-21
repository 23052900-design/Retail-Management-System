package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return repo.save(product);
    }

    @GetMapping
    public List<Product> getProducts() {
        return repo.findAll();
    }

    @PutMapping("/{id}")
public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
    product.setId(id);
    return repo.save(product);
}

@DeleteMapping("/{id}")
public String deleteProduct(@PathVariable int id) {
    repo.deleteById(id);
    return "Deleted successfully";
}
}