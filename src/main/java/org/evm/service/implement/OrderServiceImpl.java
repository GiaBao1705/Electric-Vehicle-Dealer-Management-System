package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.evm.domain.constant.OrderStatus;
import org.evm.domain.dto.request.CreateOrderRequest;
import org.evm.domain.dto.request.OrderItemRequest;
import org.evm.domain.dto.request.UpdateOrderItemRequest;
import org.evm.domain.dto.request.UpdateOrderRequest;
import org.evm.domain.dto.response.OrderItemResponse;
import org.evm.domain.dto.response.OrderResponse;
import org.evm.domain.entity.*;
import org.evm.mapper.OrderMapper;
import org.evm.repository.*;
import org.evm.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final DealerRepository dealerRepository;
    private final StaffRepository staffRepository;
    private final CustomerRepository customerRepository;
    private final InventoryRepository inventoryRepository;

    @Override
    @Transactional
    public OrderResponse create(CreateOrderRequest request) {
        // Validate entities exist
        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + request.getDealerId()));

        Staff staff = staffRepository.findById(request.getStaffId())
                .orElseThrow(() -> new EntityNotFoundException("Staff not found with id: " + request.getStaffId()));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(
                        () -> new EntityNotFoundException("Customer not found with id: " + request.getCustomerId()));

        // Verify staff belongs to the dealer
        if (staff.getDealer() == null || !staff.getDealer().getId().equals(dealer.getId())) {
            throw new IllegalArgumentException("Staff does not belong to the specified dealer");
        }

        // Generate order number
        String orderNo = generateOrderNumber();

        // Create order
        Order order = Order.builder()
                .dealer(dealer)
                .staff(staff)
                .customer(customer)
                .orderNo(orderNo)
                .totalPrice(BigDecimal.ZERO)
                .status(OrderStatus.PENDING)
                .orderDate(LocalDateTime.now())
                .build();

        Order savedOrder = orderRepository.save(order);

        // Create order items and calculate total
        BigDecimal totalPrice = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.getItems()) {
            Inventory inventory = inventoryRepository.findById(itemRequest.getInventoryId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Inventory not found with id: " + itemRequest.getInventoryId()));

            // Check if enough quantity is available
            if (inventory.getQtyOnHand() < itemRequest.getQuantity()) {
                throw new IllegalArgumentException(
                        "Insufficient inventory for model: " + inventory.getModels().getName());
            }

            // Get price from vehicle model
            BigDecimal unitPrice = inventory.getModels().getBasePrice();
            if (unitPrice == null) {
                throw new IllegalArgumentException("Base price not set for model: " + inventory.getModels().getName());
            }

            BigDecimal discountAmount = itemRequest.getDiscountAmount() != null ? itemRequest.getDiscountAmount()
                    : BigDecimal.ZERO;
            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(itemRequest.getQuantity()))
                    .subtract(discountAmount);

            OrderItem orderItem = OrderItem.builder()
                    .order(savedOrder)
                    .quantity(itemRequest.getQuantity())
                    .unitPrice(unitPrice)
                    .discountAmount(discountAmount)
                    .lineTotal(lineTotal)
                    .build();

            orderItems.add(orderItem);
            totalPrice = totalPrice.add(lineTotal);

            // Update inventory quantity (both on hand and reserved)
            inventory.setQtyOnHand(inventory.getQtyOnHand() - itemRequest.getQuantity());
            inventory.setQtyReserved(inventory.getQtyReserved() + itemRequest.getQuantity());
            inventoryRepository.save(inventory);
        }

        orderItemRepository.saveAll(orderItems);

        // Update order total price
        savedOrder.setTotalPrice(totalPrice);
        Order finalOrder = orderRepository.save(savedOrder);

        // Build response with items
        OrderResponse response = OrderMapper.toDto(finalOrder);
        List<OrderItemResponse> itemResponses = orderItems.stream()
                .map(OrderMapper::toItemDto)
                .toList();
        response.setItems(itemResponses);

        return response;
    }

    @Override
    public List<OrderResponse> findAll() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(this::buildOrderResponseWithItems)
                .toList();
    }

    @Override
    public OrderResponse findById(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + id));
        return buildOrderResponseWithItems(order);
    }

    @Override
    public List<OrderResponse> findByDealerId(UUID dealerId) {
        // Verify dealer exists
        dealerRepository.findById(dealerId)
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + dealerId));

        List<Order> orders = orderRepository.findByDealerId(dealerId);
        return orders.stream()
                .map(this::buildOrderResponseWithItems)
                .toList();
    }

    @Override
    @Transactional
    public OrderResponse update(UUID id, UpdateOrderRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + id));

        // Validate status transition
        validateStatusTransition(order.getStatus(), request.getStatus());

        order.setStatus(request.getStatus());
        Order updated = orderRepository.save(order);

        return buildOrderResponseWithItems(updated);
    }

    @Override
    public void cancel(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + id));

        // Only allow cancellation of PENDING or CONFIRMED orders
        if (order.getStatus() != OrderStatus.PENDING && order.getStatus() != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Cannot cancel order with status: " + order.getStatus());
        }

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);

        // Restore inventory quantities
        List<OrderItem> items = orderItemRepository.findByOrderId(id);
        for (OrderItem item : items) {

            // Note: We need to track which inventory was used, for now we'll skip
            // restoration
            // In a real system, you'd need to link OrderItem to Inventory
        }
    }

    @Override
    public OrderResponse removeItem(UUID orderId, UUID itemId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));

        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new EntityNotFoundException("Order item not found with id: " + itemId));

        if (!item.getOrder().getId().equals(order.getId())) {
            throw new IllegalArgumentException("Order item does not belong to the specified order");
        }

        // Restore inventory quantity
        // Note: We need to track which inventory was used, for now we'll skip
        // restoration
        // In a real system, you'd need to link OrderItem to Inventory

        // Update order total price
        BigDecimal newTotal = order.getTotalPrice().subtract(item.getLineTotal());
        order.setTotalPrice(newTotal);
        orderRepository.save(order);

        // Remove order item
        orderItemRepository.delete(item);

        return buildOrderResponseWithItems(order);
    }

    @Override
    @Transactional
    public OrderResponse updateItem(UUID orderId, UUID itemId, UpdateOrderItemRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));

        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new EntityNotFoundException("Order item not found with id: " + itemId));

        if (!item.getOrder().getId().equals(order.getId())) {
            throw new IllegalArgumentException("Order item does not belong to the specified order");
        }

        if (request.getQuantity() == null && request.getDiscountAmount() == null) {
            throw new IllegalArgumentException("At least one field must be provided to update an order item");
        }

        int newQuantity = request.getQuantity() != null ? request.getQuantity() : item.getQuantity();
        if (newQuantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        BigDecimal discountAmount = request.getDiscountAmount() != null
                ? request.getDiscountAmount()
                : item.getDiscountAmount() != null ? item.getDiscountAmount() : BigDecimal.ZERO;

        BigDecimal unitPrice = item.getUnitPrice();
        if (unitPrice == null) {
            throw new IllegalStateException("Order item unit price is not set");
        }

        BigDecimal newLineTotal = unitPrice.multiply(BigDecimal.valueOf(newQuantity)).subtract(discountAmount);
        if (newLineTotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Line total cannot be negative");
        }

        BigDecimal originalLineTotal = item.getLineTotal() != null ? item.getLineTotal() : BigDecimal.ZERO;
        BigDecimal currentOrderTotal = order.getTotalPrice() != null ? order.getTotalPrice() : BigDecimal.ZERO;

        item.setQuantity(newQuantity);
        item.setDiscountAmount(discountAmount);
        item.setLineTotal(newLineTotal);
        orderItemRepository.save(item);

        order.setTotalPrice(currentOrderTotal.subtract(originalLineTotal).add(newLineTotal));
        Order updatedOrder = orderRepository.save(order);

        return buildOrderResponseWithItems(updatedOrder);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + id));

        // Only allow deletion of PENDING or CANCELLED orders
        if (order.getStatus() != OrderStatus.PENDING && order.getStatus() != OrderStatus.CANCELLED) {
            throw new IllegalStateException("Cannot delete order with status: " + order.getStatus());
        }

        // Restore inventory quantities
        List<OrderItem> items = orderItemRepository.findByOrderId(id);
        for (OrderItem item : items) {
            // Note: We need to track which inventory was used, for now we'll skip
            // restoration
            // In a real system, you'd need to link OrderItem to Inventory
        }

        orderRepository.delete(order);
    }

    private OrderResponse buildOrderResponseWithItems(Order order) {
        OrderResponse response = OrderMapper.toDto(order);
        List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());
        List<OrderItemResponse> itemResponses = items.stream()
                .map(OrderMapper::toItemDto)
                .toList();
        response.setItems(itemResponses);
        return response;
    }

    private String generateOrderNumber() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        return "ORD-" + timestamp + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }

    private void validateStatusTransition(OrderStatus currentStatus, OrderStatus newStatus) {
        // Define valid status transitions
        if (currentStatus == OrderStatus.CANCELLED || currentStatus == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot change status from " + currentStatus);
        }

        if (currentStatus == OrderStatus.PENDING && newStatus == OrderStatus.ALLOCATED) {
            throw new IllegalStateException("Order must be CONFIRMED before ALLOCATED");
        }
    }
}
