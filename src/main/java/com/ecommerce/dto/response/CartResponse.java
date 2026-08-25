package com.ecommerce.dto.response;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartResponse {
    private Long id;
    private Long userId;
    private List<CartItemResponse> items = new ArrayList<>();
    private Integer totalItems;
    private BigDecimal totalPrice;

    public CartResponse() {
    }

    public CartResponse(Long id, Long userId, List<CartItemResponse> items, Integer totalItems, BigDecimal totalPrice) {
        this.id = id;
        this.userId = userId;
        this.items = items != null ? items : new ArrayList<>();
        this.totalItems = totalItems;
        this.totalPrice = totalPrice;
    }

    public static CartResponseBuilder builder() {
        return new CartResponseBuilder();
    }

    public static class CartResponseBuilder {
        private Long id;
        private Long userId;
        private List<CartItemResponse> items = new ArrayList<>();
        private Integer totalItems;
        private BigDecimal totalPrice;

        public CartResponseBuilder id(Long id) { this.id = id; return this; }
        public CartResponseBuilder userId(Long userId) { this.userId = userId; return this; }
        public CartResponseBuilder items(List<CartItemResponse> items) { this.items = items; return this; }
        public CartResponseBuilder totalItems(Integer totalItems) { this.totalItems = totalItems; return this; }
        public CartResponseBuilder totalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; return this; }

        public CartResponse build() {
            return new CartResponse(id, userId, items, totalItems, totalPrice);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<CartItemResponse> getItems() { return items; }
    public void setItems(List<CartItemResponse> items) { this.items = items; }
    public Integer getTotalItems() { return totalItems; }
    public void setTotalItems(Integer totalItems) { this.totalItems = totalItems; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
}
