package com.example.shoppingcart.service;

import com.example.shoppingcart.model.CartItem;
import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.model.ShoppingCart;
import com.example.shoppingcart.repository.ProductRepository;
import com.example.shoppingcart.repository.ShoppingCartRepository;
import org.springframework.stereotype.Service;

@Service
public class ShoppingCartService {

    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductRepository productRepository;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductRepository productRepository) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productRepository = productRepository;
    }

    public ShoppingCart getCartByUser(String userId) {
        return shoppingCartRepository.findByUserId(userId)
                .orElseGet(() -> shoppingCartRepository.save(new ShoppingCart(null, userId)));
    }

    public ShoppingCart addItem(String userId, String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));

        ShoppingCart cart = getCartByUser(userId);

        CartItem existing = cart.getItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            cart.getItems().add(new CartItem(product.getId(), product.getName(), product.getPrice(), quantity));
        }

        return shoppingCartRepository.save(cart);
    }

    public ShoppingCart removeItem(String userId, String productId) {
        ShoppingCart cart = getCartByUser(userId);
        cart.getItems().removeIf(item -> item.getProductId().equals(productId));
        return shoppingCartRepository.save(cart);
    }

    public ShoppingCart clearCart(String userId) {
        ShoppingCart cart = getCartByUser(userId);
        cart.getItems().clear();
        return shoppingCartRepository.save(cart);
    }
}
