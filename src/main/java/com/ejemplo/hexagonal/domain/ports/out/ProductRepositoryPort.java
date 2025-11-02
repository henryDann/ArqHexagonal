package com.ejemplo.hexagonal.domain.ports.out;

import com.ejemplo.hexagonal.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    List<Product> findByActiveTrue();

    List<Product> findByNameContaining(String name);

    void deleteById(Long id);

    boolean existsById(Long id);
}
