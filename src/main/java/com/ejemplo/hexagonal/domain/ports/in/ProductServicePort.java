package com.ejemplo.hexagonal.domain.ports.in;

import com.ejemplo.hexagonal.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductServicePort {

    Product createProduct(Product product);

    Optional<Product> getProductById(Long id);

    List<Product> getAllProducts();

    List<Product> getActiveProducts();

    List<Product> searchProductsByName(String name);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);

    void activateProduct(Long id);

    void deactivateProduct(Long id);

    void increaseStock(Long id, Integer quantity);

    void decreaseStock(Long id, Integer quantity);
}
