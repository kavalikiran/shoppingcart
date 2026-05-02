package com.example.shoppingcart.service;

import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.model.ShoppingCart;
import com.example.shoppingcart.repository.ProductRepository;
import com.example.shoppingcart.repository.ShoppingCartRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShoppingCartServiceTest {

    @Mock
    private ShoppingCartRepository shoppingCartRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ShoppingCartService shoppingCartService;

    @Test
    void addItem_addsNewItemWhenNotPresent() {
        Product product = new Product("p1", "P1001", "Laptop", "desc", new BigDecimal("1000"));
        ShoppingCart cart = new ShoppingCart("c1", "user1");

        when(productRepository.findById("p1")).thenReturn(Optional.of(product));
        when(shoppingCartRepository.findByUserId("user1")).thenReturn(Optional.of(cart));
        when(shoppingCartRepository.save(any(ShoppingCart.class))).thenAnswer(inv -> inv.getArgument(0));

        ShoppingCart result = shoppingCartService.addItem("user1", "p1", 2);

        assertEquals(1, result.getItems().size());
        assertEquals(2, result.getItems().get(0).getQuantity());
        assertEquals(new BigDecimal("2000"), result.getGrandTotal());
        verify(shoppingCartRepository).save(cart);
    }

    @Test
    void addItem_throwsWhenProductNotFound() {
        when(productRepository.findById("missing")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> shoppingCartService.addItem("user1", "missing", 1));
    }
}
