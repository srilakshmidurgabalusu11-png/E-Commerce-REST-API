package com.ecommerce.dto.request;

import com.ecommerce.entity.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateOrderStatusRequest {

    @NotNull(message = "Order status is required")
    private OrderStatus orderStatus;

    public UpdateOrderStatusRequest() {
    }

    public UpdateOrderStatusRequest(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public static UpdateOrderStatusRequestBuilder builder() {
        return new UpdateOrderStatusRequestBuilder();
    }

    public static class UpdateOrderStatusRequestBuilder {
        private OrderStatus orderStatus;

        public UpdateOrderStatusRequestBuilder orderStatus(OrderStatus orderStatus) {
            this.orderStatus = orderStatus;
            return this;
        }

        public UpdateOrderStatusRequest build() {
            return new UpdateOrderStatusRequest(orderStatus);
        }
    }

    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
}
