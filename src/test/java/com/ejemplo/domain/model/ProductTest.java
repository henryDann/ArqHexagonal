package com.ejemplo.hexagonal.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void shouldCreateValidProduct() {
        Product product = new Product("Laptop", "Gaming laptop", 999.99, 10);
        assertNotNull(product);
        assertEquals("Laptop", product.getName());
        assertEquals("Gaming laptop", product.getDescription());
        assertEquals(999.99, product.getPrice());
        assertEquals(10, product.getStock());
        assertTrue(product.isActive());
    }

    @Test
    void shouldThrowExceptionWhenNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("", "Description", 100.0, 5);
        });
    }

    @Test
    void shouldUpdateProductSuccessfully() {
        Product product = new Product("Old Name", "Old Desc", 50.0, 5);
        product.update("New Name", "New Desc", 75.0, 10);
        assertEquals("New Name", product.getName());
        assertEquals("New Desc", product.getDescription());
        assertEquals(75.0, product.getPrice());
        assertEquals(10, product.getStock());
    }

    @Test
    void shouldIncreaseStock() {
        Product product = new Product("Product", "Desc", 10.0, 5);
        product.increaseStock(3);
        assertEquals(8, product.getStock());
    }

    @Test
    void shouldThrowExceptionWhenDecreasingMoreThanAvailableStock() {
        Product product = new Product("Product", "Desc", 10.0, 5);
        assertThrows(IllegalArgumentException.class, () -> {
            product.decreaseStock(10);
        });
    }
}
