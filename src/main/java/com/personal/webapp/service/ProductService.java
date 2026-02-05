package com.personal.webapp.service;

import com.personal.webapp.model.Product;
import com.personal.webapp.repository.ProductRepository;
//import org.springframework.dao.OptimisticLockingFailureException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
//import org.springframework.orm.ObjectOptimisticLockingFailureException;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    @Transactional
    @RateLimiter(name="purchaseLimiter")
    @CircuitBreaker(name="purchaseBreaker")
    public String purchaseProduct(Long productId){

        Product product = repository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getStockQuantity() > 0) {
            // --- CONCURRENCY TEST BLOCK ---
            // This simulates a long-running process (like a payment gateway call)
            // which allows multiple Postman requests to "overlap" their versions.
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            product.setStockQuantity(product.getStockQuantity() - 1);
            repository.save(product);
            return "Purchase successful!! Remaining stock: " + product.getStockQuantity();
        } else {
            return "Sold out!";
        }
    }
}
