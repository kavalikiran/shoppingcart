package com.example.shoppingcart.config;

import com.example.shoppingcart.controller.ProductController;
import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.repository.ProductRepository;
import com.example.shoppingcart.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @MockBean
    private ProductRepository productRepository;

    @Test
    void getProducts_isPublic() throws Exception {
        when(productService.findAll()).thenReturn(List.of(
                new Product("1", "P1001", "Laptop", "desc", new BigDecimal("1000"))
        ));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk());
    }

    @Test
    void postProducts_requiresAuthentication() throws Exception {
        String payload = """
                {
                  "sku": "P9999",
                  "name": "Test Product",
                  "description": "desc",
                  "price": 99.99
                }
                """;

        when(productService.save(any(Product.class))).thenReturn(
                new Product("10", "P9999", "Test Product", "desc", new BigDecimal("99.99"))
        );

        mockMvc.perform(post("/api/products")
                        .contentType(APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isUnauthorized());
    }
}
