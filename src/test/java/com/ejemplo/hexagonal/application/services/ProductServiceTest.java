package com.ejemplo.hexagonal.application.services;

import com.ejemplo.hexagonal.domain.model.Product;
import com.ejemplo.hexagonal.domain.ports.out.ProductRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProductSuccessfully() {
        Product product = new Product("Test Product", "Description", 100.0, 10);
        when(productRepositoryPort.save(any(Product.class))).thenReturn(product);
        when(productRepositoryPort.findAll()).thenReturn(Arrays.asList());

        Product result = productService.createProduct(product);

        assertNotNull(result);
        assertEquals("Test Product", result.getName());
        verify(productRepositoryPort, times(1)).save(product);
    }

    @Test
    void shouldGetAllProducts() {
        Product product1 = new Product("Product 1", "Desc 1", 100.0, 10);
        Product product2 = new Product("Product 2", "Desc 2", 200.0, 5);
        when(productRepositoryPort.findAll()).thenReturn(Arrays.asList(product1, product2));

        List<Product> products = productService.getAllProducts();

        assertEquals(2, products.size());
        verify(productRepositoryPort, times(1)).findAll();
    }

    @Test
    void shouldGetProductById() {
        Long productId = 1L;
        Product product = new Product("Product", "Description", 100.0, 10);
        when(productRepositoryPort.findById(productId)).thenReturn(Optional.of(product));

        Optional<Product> result = productService.getProductById(productId);

        assertTrue(result.isPresent());
        assertEquals("Product", result.get().getName());
    }
}
