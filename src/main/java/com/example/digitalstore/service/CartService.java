package com.example.digitalstore.service;

import com.example.digitalstore.entity.Cart;
import com.example.digitalstore.entity.CartItem;
import com.example.digitalstore.entity.Product;
import com.example.digitalstore.repository.CartItemRepository;
import com.example.digitalstore.repository.CartRepository;
import com.example.digitalstore.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartItem addProductToCart(Long cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException("Корзина не найдена"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Товар не найден"));

        CartItem item = CartItem.builder()
                .cart(cart)
                .product(product)
                .quantity(1)
                .build();

        return cartItemRepository.save(item);
    }

    public List<CartItem> getCartItems(Long cartId) {
        return cartItemRepository.findByCartId(cartId);
    }

    public void removeItem(Long itemId) {
        cartItemRepository.deleteById(itemId);
    }
}
