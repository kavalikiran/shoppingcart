package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.CartItem;
import com.example.shoppingcart.model.ShoppingCart;
import com.example.shoppingcart.repository.ProductRepository;
import com.example.shoppingcart.service.ShoppingCartService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ShoppingCartController.class)
@AutoConfigureMockMvc(addFilters = false)
class ShoppingCartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ShoppingCartService shoppingCartService;

    @MockBean
    private ProductRepository productRepository;

    @Test
    void getCart_returnsCart() throws Exception {
        ShoppingCart cart = new ShoppingCart("c1", "user1");
        cart.setItems(List.of(new CartItem("p1", "Laptop", new BigDecimal("1000"), 1)));
        when(shoppingCartService.getCartByUser("user1")).thenReturn(cart);

        mockMvc.perform(get("/api/carts/user1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value("user1"))
                .andExpect(jsonPath("$.items[0].productId").value("p1"));
    }

    @Test
    void addItem_returnsUpdatedCart() throws Exception {
        ShoppingCart cart = new ShoppingCart("c1", "user1");
        cart.setItems(List.of(new CartItem("p1", "Laptop", new BigDecimal("1000"), 2)));
        when(shoppingCartService.addItem("user1", "p1", 2)).thenReturn(cart);

        mockMvc.perform(post("/api/carts/user1/items")
                        .param("productId", "p1")
                        .param("quantity", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items[0].quantity").value(2));
    }

    @Test
    void clearCart_returnsEmptiedCart() throws Exception {
        ShoppingCart empty = new ShoppingCart("c1", "user1");
        empty.setItems(List.of());
        when(shoppingCartService.clearCart("user1")).thenReturn(empty);

        mockMvc.perform(delete("/api/carts/user1/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items").isArray())
                .andExpect(jsonPath("$.items").isEmpty());
    }
}
