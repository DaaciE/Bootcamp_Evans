package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);
    }

    @Test
    void search_shouldReturnAllProductsIncludingNonFeatured() {
            // Arrange
            Product product1 = new Product();
            product1.setProductId(1);
            product1.setName("Vinyl A");
            product1.setPrice(new BigDecimal("25.00"));
            product1.setFeatured(true);

            Product product2 = new Product();
            product2.setProductId(2);
            product2.setName("Vinyl B");
            product2.setPrice(new BigDecimal("30.00"));
            product2.setFeatured(false);

            when(productRepository.findAll())
                    .thenReturn(List.of(product1, product2));

        //act
        List<Product> result = productService.search(null, null, null, null);

        //assert
        assertEquals(2, result.size());
        assertTrue(result.contains(product1));
        assertTrue(result.contains(product2));
    }

    @Test
    void update_shouldUpdateStockQuantity() {
        // Arrange
        Product existingProduct = new Product();
        existingProduct.setProductId(1);
        existingProduct.setStock(50);

        Product updatedProduct = new Product();
        updatedProduct.setStock(100);

        when(productRepository.findById(1))
                .thenReturn(Optional.of(existingProduct));

        when(productRepository.save(existingProduct))
                .thenReturn(existingProduct);

        // Act
        Product result = productService.update(1, updatedProduct);

        // Assert
        assertEquals(100, result.getStock());

    }

    @Test
    void listByCategoryId() {
    }

    @Test
    void getById() {
    }

    @Test
    void create() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }
}