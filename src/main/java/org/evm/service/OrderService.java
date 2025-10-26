package org.evm.service;

import org.evm.domain.dto.request.CreateOrderRequest;
import org.evm.domain.dto.request.UpdateOrderItemRequest;
import org.evm.domain.dto.request.UpdateOrderRequest;
import org.evm.domain.dto.response.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderResponse create(CreateOrderRequest request);

    List<OrderResponse> findAll();

    OrderResponse findById(UUID id);

    List<OrderResponse> findByDealerId(UUID dealerId);

    OrderResponse update(UUID id, UpdateOrderRequest request);

    void cancel(UUID id);

    OrderResponse removeItem(UUID orderId, UUID itemId);

    OrderResponse updateItem(UUID orderId, UUID itemId, UpdateOrderItemRequest request);

    void delete(UUID id);
}
