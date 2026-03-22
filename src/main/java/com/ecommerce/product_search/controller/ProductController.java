package com.ecommerce.product_search.controller;

import com.ecommerce.product_search.model.Product;
import com.ecommerce.product_search.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // Insert sample data when app starts
    @PostConstruct
    public void insertSampleData() {
        productRepository.save(new Product("Laptop",       "Electronics",  55000.00));
        productRepository.save(new Product("Mouse",        "Electronics",    799.00));
        productRepository.save(new Product("Keyboard",     "Electronics",   2500.00));
        productRepository.save(new Product("Desk",         "Furniture",    12000.00));
        productRepository.save(new Product("Chair",        "Furniture",     8000.00));
        productRepository.save(new Product("Notebook",     "Stationery",     150.00));
        productRepository.save(new Product("Pen Set",      "Stationery",     250.00));
        productRepository.save(new Product("Monitor",      "Electronics",  15000.00));
        productRepository.save(new Product("Headphones",   "Electronics",   3500.00));
        productRepository.save(new Product("Bookshelf",    "Furniture",     5000.00));
        System.out.println("Sample products inserted!");
    }

    // GET all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    // GET by category - derived query
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        List<Product> products = productRepository.findByCategory(category);
        if (products.isEmpty()) {
            return ResponseEntity.status(404).body("No products found in category: " + category);
        }
        return ResponseEntity.ok(products);
    }

    // GET by price range - derived query
    @GetMapping("/filter")
    public ResponseEntity<?> filterByPrice(@RequestParam double min, @RequestParam double max) {
        List<Product> products = productRepository.findByPriceBetween(min, max);
        if (products.isEmpty()) {
            return ResponseEntity.status(404).body("No products found in range: " + min + " - " + max);
        }
        return ResponseEntity.ok(products);
    }

    // GET sorted by price - JPQL
    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSortedProducts() {
        return ResponseEntity.ok(productRepository.findAllSortedByPrice());
    }

    // GET expensive products above price - JPQL
    @GetMapping("/expensive/{price}")
    public ResponseEntity<?> getExpensiveProducts(@PathVariable double price) {
        List<Product> products = productRepository.findExpensiveProducts(price);
        if (products.isEmpty()) {
            return ResponseEntity.status(404).body("No products found above price: " + price);
        }
        return ResponseEntity.ok(products);
    }
}