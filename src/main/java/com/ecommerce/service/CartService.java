package com.ecommerce.service;

import com.ecommerce.dto.request.AddCartItemRequest;
import com.ecommerce.dto.request.UpdateCartItemRequest;
import com.ecommerce.dto.response.CartResponse;

public interface CartService {
    CartResponse getCartByUserEmail(String userEmail);
    CartResponse addItemToCart(String userEmail, AddCartItemRequest request);
    CartResponse updateCartItem(String userEmail, Long productId, UpdateCartItemRequest request);
    CartResponse removeCartItem(String userEmail, Long productId);
    void clearCart(String userEmail);
}
