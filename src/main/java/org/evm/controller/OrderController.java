package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateOrderRequest;
import org.evm.domain.dto.request.UpdateOrderItemRequest;
import org.evm.domain.dto.request.UpdateOrderRequest;
import org.evm.domain.dto.response.OrderResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "orders")
@Tag(name = "Order", description = "Order management endpoints")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Create order", description = "Create a new order and update inventory. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@Valid @RequestBody CreateOrderRequest request) {
        var result = orderService.create(request);
        return Responses.ok(result, "Order created successfully");
    }

    @GetMapping
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Get all orders", description = "Retrieve all orders. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrders() {
        var result = orderService.findAll();
        return Responses.ok(result, "Orders retrieved successfully");
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Get order by ID", description = "Retrieve a specific order by ID. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable UUID id) {
        var result = orderService.findById(id);
        return Responses.ok(result, "Order retrieved successfully");
    }

    @GetMapping("/dealer/{dealerId}")
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Get orders by dealer", description = "Retrieve all orders for a specific dealer. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByDealer(@PathVariable UUID dealerId) {
        var result = orderService.findByDealerId(dealerId);
        return Responses.ok(result, "Dealer orders retrieved successfully");
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Update order", description = "Update order status. Requires ADMIN or DEALER_MANAGER role.")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrder(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateOrderRequest request) {
        var result = orderService.update(id, request);
        return Responses.ok(result, "Order updated successfully");
    }

//    @PutMapping("/{id}/cancel")
//    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
//    @Operation(summary = "Cancel order", description = "Cancel an order. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
//    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(@PathVariable UUID id) {
//        var result = orderService.cancel(id);
//        return Responses.ok(result, "Order cancelled successfully");
//    }


    @DeleteMapping("/{orderId}/items/{itemId}")
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Remove Item Order", description = "Remove specific item of an Order. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<OrderResponse>> removeItemOrder(@PathVariable UUID orderId, @PathVariable UUID itemId) {
        var result = orderService.removeItem(orderId, itemId);
        return Responses.ok(result, "Item removed from order successfully");
    }

    @PutMapping("/{orderId}/items/{itemId}")
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager, @roles.DealerStaff)")
    @Operation(summary = "Update Item Order", description = "Update a specific item of an Order. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<OrderResponse>> updateItemOrder(
            @PathVariable UUID orderId,
            @PathVariable UUID itemId,
            @Valid @RequestBody UpdateOrderItemRequest request) {
        var result = orderService.updateItem(orderId, itemId, request);
        return Responses.ok(result, "Order item updated successfully");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole(@roles.Admin, @roles.DealerManager)")
    @Operation(summary = "Delete order", description = "Delete an order (only PENDING or CANCELLED). Requires ADMIN or DEALER_MANAGER role.")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(@PathVariable UUID id) {
        orderService.delete(id);
        return Responses.ok(null, "Order deleted successfully");
    }
}
