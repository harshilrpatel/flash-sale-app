package com.personal.webapp.controller;

import com.personal.webapp.model.Product;
import com.personal.webapp.repository.ProductRepository;
import com.personal.webapp.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repository;
    private final ProductService productService;

    public ProductController(ProductRepository repository, ProductService productService){
        this.repository = repository;
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    @PostMapping("/{id}/purchase")
    public ResponseEntity<String> purchase(@PathVariable Long id){
        try {
            String result = productService.purchaseProduct(id);
            return ResponseEntity.ok(result);
        }
        catch(org.springframework.dao.OptimisticLockingFailureException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("System busy: Someone else just bought this item. Please try again!");

        }

    }

}
