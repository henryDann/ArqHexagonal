package com.ejemplo.hexagonal.application.services;

import com.ejemplo.hexagonal.domain.model.Product;
import com.ejemplo.hexagonal.domain.ports.in.ProductServicePort;
import com.ejemplo.hexagonal.domain.ports.out.ProductRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductService implements ProductServicePort {

    private final ProductRepositoryPort productRepositoryPort;

    public ProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Product createProduct(Product product) {
        // Validaciones adicionales a nivel de aplicación
        if (productRepositoryPort.findAll().stream()
                .anyMatch(p -> p.getName().equalsIgnoreCase(product.getName()))) {
            throw new IllegalArgumentException("Product with this name already exists");
        }
        return productRepositoryPort.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getProductById(Long id) {
        return productRepositoryPort.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getActiveProducts() {
        return productRepositoryPort.findByActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> searchProductsByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Search name cannot be empty");
        }
        return productRepositoryPort.findByNameContaining(name.trim());
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = productRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));

        // Actualizar el producto existente
        existingProduct.update(
                productDetails.getName(),
                productDetails.getDescription(),
                productDetails.getPrice(),
                productDetails.getStock());

        return productRepositoryPort.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepositoryPort.existsById(id)) {
            throw new IllegalArgumentException("Product not found with id: " + id);
        }
        productRepositoryPort.deleteById(id);
    }

    @Override
    public void activateProduct(Long id) {
        Product product = productRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.activate();
        productRepositoryPort.save(product);
    }

    @Override
    public void deactivateProduct(Long id) {
        Product product = productRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.deactivate();
        productRepositoryPort.save(product);
    }

    @Override
    public void increaseStock(Long id, Integer quantity) {
        Product product = productRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.increaseStock(quantity);
        productRepositoryPort.save(product);
    }

    @Override
    public void decreaseStock(Long id, Integer quantity) {
        Product product = productRepositoryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id: " + id));
        product.decreaseStock(quantity);
        productRepositoryPort.save(product);
    }
}
