package com.ecommerce.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AddCartItemRequest {

    @NotNull(message = "Product ID is required")
    private Long productId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    public AddCartItemRequest() {
    }

    public AddCartItemRequest(Long productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public static AddCartItemRequestBuilder builder() {
        return new AddCartItemRequestBuilder();
    }

    public static class AddCartItemRequestBuilder {
        private Long productId;
        private Integer quantity;

        public AddCartItemRequestBuilder productId(Long productId) { this.productId = productId; return this; }
        public AddCartItemRequestBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }

        public AddCartItemRequest build() {
            return new AddCartItemRequest(productId, quantity);
        }
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
