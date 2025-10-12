package org.evm.mapper;

import org.evm.domain.dto.response.OrderItemResponse;
import org.evm.domain.dto.response.OrderResponse;
import org.evm.domain.entity.Order;
import org.evm.domain.entity.OrderItem;

import java.util.Collections;

public class OrderMapper {
    public static OrderResponse toDto(Order order) {
        if (order == null)
            return null;
        return OrderResponse.builder()
                .id(order.getId())
                .orderNo(order.getOrderNo())
                .dealerId(order.getDealer() != null ? order.getDealer().getId() : null)
                .dealerName(order.getDealer() != null ? order.getDealer().getName() : null)
                .staffId(order.getStaff() != null ? order.getStaff().getId() : null)
                .staffName(order.getStaff() != null ? order.getStaff().getFullName() : null)
                .customerId(order.getCustomer() != null ? order.getCustomer().getId() : null)
                .customerName(order.getCustomer() != null ? order.getCustomer().getFullName() : null)
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .orderDate(order.getOrderDate())
                .createdAt(order.getCreatedAt() != null ? order.getCreatedAt().toLocalDateTime() : null)
                .items(Collections.emptyList())
                .build();
    }

    public static OrderItemResponse toItemDto(OrderItem item) {
        if (item == null)
            return null;
        return OrderItemResponse.builder()
                .id(item.getId())
                .orderId(item.getOrder() != null ? item.getOrder().getId() : null)
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .discountAmount(item.getDiscountAmount())
                .lineTotal(item.getLineTotal())
                .build();
    }
}
