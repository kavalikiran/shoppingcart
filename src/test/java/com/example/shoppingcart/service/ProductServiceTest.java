package com.example.shoppingcart.service;

import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void findAll_returnsProductsFromRepository() {
        List<Product> products = List.of(
                new Product("1", "P1001", "Laptop", "desc", new BigDecimal("1000"))
        );
        when(productRepository.findAll()).thenReturn(products);

        List<Product> result = productService.findAll();

        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
        verify(productRepository).findAll();
    }

    @Test
    void save_persistsProduct() {
        Product product = new Product(null, "P1002", "Mouse", "desc", new BigDecimal("500"));
        Product saved = new Product("10", "P1002", "Mouse", "desc", new BigDecimal("500"));
        when(productRepository.save(product)).thenReturn(saved);

        Product result = productService.save(product);

        assertEquals("10", result.getId());
        assertEquals("P1002", result.getSku());
        verify(productRepository).save(product);
    }
}
