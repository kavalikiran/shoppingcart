package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.ShoppingCart;
import com.example.shoppingcart.service.ShoppingCartService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/carts")
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    public ShoppingCartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @GetMapping("/{userId}")
    public ShoppingCart getCart(@PathVariable String userId) {
        return shoppingCartService.getCartByUser(userId);
    }

    @PostMapping("/{userId}/items")
    public ShoppingCart addItem(
            @PathVariable String userId,
            @RequestParam @NotBlank String productId,
            @RequestParam(defaultValue = "1") @Min(1) int quantity) {
        return shoppingCartService.addItem(userId, productId, quantity);
    }

    @DeleteMapping("/{userId}/items/{productId}")
    public ShoppingCart removeItem(@PathVariable String userId, @PathVariable String productId) {
        return shoppingCartService.removeItem(userId, productId);
    }

    @DeleteMapping("/{userId}/items")
    public ShoppingCart clearCart(@PathVariable String userId) {
        return shoppingCartService.clearCart(userId);
    }
}
