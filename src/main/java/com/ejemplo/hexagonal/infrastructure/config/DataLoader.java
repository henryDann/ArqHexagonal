package com.ejemplo.hexagonal.infrastructure.config;

import com.ejemplo.hexagonal.domain.ports.in.ProductServicePort;
import com.ejemplo.hexagonal.domain.model.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(ProductServicePort productService) {
        return args -> {
            // Crear algunos productos de ejemplo
            Product laptop = new Product("Laptop Gaming", "High-performance gaming laptop", 1299.99, 15);
            Product mouse = new Product("Wireless Mouse", "Ergonomic wireless mouse", 29.99, 50);
            Product keyboard = new Product("Mechanical Keyboard", "RGB mechanical keyboard", 89.99, 25);

            productService.createProduct(laptop);
            productService.createProduct(mouse);
            productService.createProduct(keyboard);

            System.out.println("Sample data loaded successfully!");
        };
    }
}
