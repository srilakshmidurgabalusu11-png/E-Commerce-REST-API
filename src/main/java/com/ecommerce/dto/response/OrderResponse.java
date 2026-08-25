package com.ecommerce.dto.response;

import com.ecommerce.entity.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderResponse {
    private Long id;
    private Long userId;
    private String userEmail;
    private String userName;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private LocalDateTime createdAt;
    private List<OrderItemResponse> orderItems = new ArrayList<>();

    public OrderResponse() {
    }

    public OrderResponse(Long id, Long userId, String userEmail, String userName, BigDecimal totalAmount, OrderStatus orderStatus, LocalDateTime createdAt, List<OrderItemResponse> orderItems) {
        this.id = id;
        this.userId = userId;
        this.userEmail = userEmail;
        this.userName = userName;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.createdAt = createdAt;
        this.orderItems = orderItems != null ? orderItems : new ArrayList<>();
    }

    public static OrderResponseBuilder builder() {
        return new OrderResponseBuilder();
    }

    public static class OrderResponseBuilder {
        private Long id;
        private Long userId;
        private String userEmail;
        private String userName;
        private BigDecimal totalAmount;
        private OrderStatus orderStatus;
        private LocalDateTime createdAt;
        private List<OrderItemResponse> orderItems = new ArrayList<>();

        public OrderResponseBuilder id(Long id) { this.id = id; return this; }
        public OrderResponseBuilder userId(Long userId) { this.userId = userId; return this; }
        public OrderResponseBuilder userEmail(String userEmail) { this.userEmail = userEmail; return this; }
        public OrderResponseBuilder userName(String userName) { this.userName = userName; return this; }
        public OrderResponseBuilder totalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; return this; }
        public OrderResponseBuilder orderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; return this; }
        public OrderResponseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public OrderResponseBuilder orderItems(List<OrderItemResponse> orderItems) { this.orderItems = orderItems; return this; }

        public OrderResponse build() {
            return new OrderResponse(id, userId, userEmail, userName, totalAmount, orderStatus, createdAt, orderItems);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<OrderItemResponse> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItemResponse> orderItems) { this.orderItems = orderItems; }
}
