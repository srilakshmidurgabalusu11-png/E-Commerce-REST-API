package com.ecommerce.service;

import com.ecommerce.dto.request.UpdateOrderStatusRequest;
import com.ecommerce.dto.response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(String userEmail);
    List<OrderResponse> getMyOrders(String userEmail);
    OrderResponse getOrderById(Long orderId, String userEmail, boolean isAdmin);
    List<OrderResponse> getAllOrders();
    OrderResponse updateOrderStatus(Long orderId, UpdateOrderStatusRequest request);
}
