package com.demo.ss12_b5.service;

import com.demo.ss12_b5.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductServiceTest {

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService();
    }

    @Test
    void getAllReturnsData() {
        Product product = new Product(null, "Laptop", 1500.0, 5);
        productService.addProduct(product);

        assertEquals(1, productService.getAll().size());
        assertEquals("Laptop", productService.getAll().get(0).getName());
    }

    @Test
    void getByIdReturnsProductWhenFound() {
        Product product = productService.addProduct(new Product(null, "Mouse", 20.0, 10));

        Product result = productService.getById(product.getId());

        assertEquals(product.getId(), result.getId());
        assertEquals("Mouse", result.getName());
    }

    @Test
    void getByIdThrowsRuntimeExceptionWhenNotFound() {
        assertThrows(RuntimeException.class, () -> productService.getById(999L));
    }

    @Test
    void addProductGeneratesId() {
        Product product = productService.addProduct(new Product(null, "Keyboard", 40.0, 7));

        assertNotNull(product.getId());
        assertEquals(1L, product.getId());
    }

    @Test
    void deleteProductRemovesProduct() {
        Product product = productService.addProduct(new Product(null, "Monitor", 300.0, 2));

        productService.deleteProduct(product.getId());

        assertTrue(productService.getAll().isEmpty());
    }
}
