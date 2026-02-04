package com.personal.webapp.config;

import com.personal.webapp.model.Product;
import com.personal.webapp.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner{

    private  final ProductRepository repository;

    public DataLoader(ProductRepository repository){
        this.repository = repository;
    }

    @Override
    public void run(String... args){
        if(repository.count() == 0){
            repository.saveAll(List.of(
                    Product.builder().name("iPhone 15").stockQuantity(10).price(999.99).build(),
                    Product.builder().name("Macbook Pro").stockQuantity(5).price(1999.99).build(),
                    Product.builder().name("AirPods").stockQuantity(50).price(249.00).build()
            ));
            System.out.println(">>> Production Database Seeded with 3 products.");
        }
    }
}
