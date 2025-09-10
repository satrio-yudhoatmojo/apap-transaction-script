package com.example.transaction_script.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.transaction_script.service.ProductService;
import com.example.transaction_script.model.Product;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/create")
    public Product createProduct(@RequestParam String name, @RequestParam double price) {
        return productService.createNewProduct(name, price);
    }

    @PutMapping("/{id}/price")
    public Product changePrice(@PathVariable String id, @RequestParam double newPrice) {
        return productService.changeProductPrice(id, newPrice);
    }

    @GetMapping("/products")
    public List<Product> listAllProducts() {
        return productService.getAllProducts();
    }
    
}
