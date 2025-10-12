package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import org.evm.domain.constant.OrderStatus;
import org.evm.domain.dto.request.CreateOrderRequest;
import org.evm.domain.dto.request.OrderItemRequest;
import org.evm.domain.dto.request.UpdateOrderRequest;
import org.evm.domain.dto.response.OrderResponse;
import org.evm.domain.entity.*;
import org.evm.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private DealerRepository dealerRepository;

    @Mock
    private StaffRepository staffRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    private UUID dealerId;
    private UUID staffId;
    private UUID customerId;
    private UUID inventoryId;
    private UUID orderId;
    private Dealer dealer;
    private Staff staff;
    private Customer customer;
    private Inventory inventory;
    private Vehicle vehicle;
    private Order order;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        dealerId = UUID.randomUUID();
        staffId = UUID.randomUUID();
        customerId = UUID.randomUUID();
        inventoryId = UUID.randomUUID();
        orderId = UUID.randomUUID();

        dealer = Dealer.builder()
                .code("D001")
                .name("Test Dealer")
                .build();
        setId(dealer, dealerId);

        staff = Staff.builder()
                .fullName("Test Staff")
                .dealer(dealer)
                .build();
        setId(staff, staffId);

        customer = Customer.builder()
                .fullName("Test Customer")
                .build();
        setId(customer, customerId);

        vehicle = Vehicle.builder()
                .vin("VIN123")
                .code("V001")
                .price(new BigDecimal("50000"))
                .build();
        setId(vehicle, UUID.randomUUID());

        inventory = Inventory.builder()
                .name("Test Inventory")
                .quantity(10)
                .dealer(dealer)
                .vehicles(vehicle)
                .build();
        setId(inventory, inventoryId);

        order = Order.builder()
                .orderNo("ORD-123")
                .dealer(dealer)
                .staff(staff)
                .customer(customer)
                .totalPrice(new BigDecimal("50000"))
                .status(OrderStatus.PENDING)
                .build();
        setId(order, orderId);
    }

    @Test
    void create_success() {
        OrderItemRequest itemRequest = OrderItemRequest.builder()
                .inventoryId(inventoryId)
                .quantity(2)
                .discountAmount(new BigDecimal("1000"))
                .build();

        CreateOrderRequest request = CreateOrderRequest.builder()
                .dealerId(dealerId)
                .staffId(staffId)
                .customerId(customerId)
                .items(List.of(itemRequest))
                .build();

        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(staffRepository.findById(staffId)).thenReturn(Optional.of(staff));
        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(inventory));
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventory);
        when(orderItemRepository.saveAll(anyList())).thenReturn(List.of());
        when(orderItemRepository.findByOrderId(any())).thenReturn(List.of());

        OrderResponse response = orderService.create(request);

        assertNotNull(response);
        assertEquals(orderId, response.getId());
        verify(orderRepository, times(2)).save(any(Order.class)); // Once initially, once to update total
        verify(inventoryRepository).save(inventory);
        assertEquals(8, inventory.getQuantity()); // 10 - 2
    }

    @Test
    void create_dealerNotFound_throwsEntityNotFoundException() {
        CreateOrderRequest request = CreateOrderRequest.builder()
                .dealerId(dealerId)
                .staffId(staffId)
                .customerId(customerId)
                .items(List.of())
                .build();

        when(dealerRepository.findById(dealerId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> orderService.create(request));
    }

    @Test
    void create_staffNotBelongingToDealer_throwsIllegalArgumentException() {
        Staff wrongStaff = Staff.builder()
                .fullName("Wrong Staff")
                .dealer(null)
                .build();
        setId(wrongStaff, staffId);

        CreateOrderRequest request = CreateOrderRequest.builder()
                .dealerId(dealerId)
                .staffId(staffId)
                .customerId(customerId)
                .items(List.of())
                .build();

        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(staffRepository.findById(staffId)).thenReturn(Optional.of(wrongStaff));

        assertThrows(IllegalArgumentException.class, () -> orderService.create(request));
    }

    @Test
    void create_insufficientInventory_throwsIllegalArgumentException() {
        OrderItemRequest itemRequest = OrderItemRequest.builder()
                .inventoryId(inventoryId)
                .quantity(20) // More than available (10)
                .build();

        CreateOrderRequest request = CreateOrderRequest.builder()
                .dealerId(dealerId)
                .staffId(staffId)
                .customerId(customerId)
                .items(List.of(itemRequest))
                .build();

        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(staffRepository.findById(staffId)).thenReturn(Optional.of(staff));
        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(inventory));

        assertThrows(IllegalArgumentException.class, () -> orderService.create(request));
    }

    @Test
    void create_inventoryNotBelongingToDealer_throwsIllegalArgumentException() {
        Dealer otherDealer = Dealer.builder()
                .code("D002")
                .name("Other Dealer")
                .build();
        setId(otherDealer, UUID.randomUUID());

        Inventory wrongInventory = Inventory.builder()
                .dealer(otherDealer)
                .vehicles(vehicle)
                .quantity(10)
                .build();
        setId(wrongInventory, inventoryId);

        OrderItemRequest itemRequest = OrderItemRequest.builder()
                .inventoryId(inventoryId)
                .quantity(2)
                .build();

        CreateOrderRequest request = CreateOrderRequest.builder()
                .dealerId(dealerId)
                .staffId(staffId)
                .customerId(customerId)
                .items(List.of(itemRequest))
                .build();

        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(staffRepository.findById(staffId)).thenReturn(Optional.of(staff));
        when(customerRepository.findById(customerId)).thenReturn(Optional.of(customer));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(inventoryRepository.findById(inventoryId)).thenReturn(Optional.of(wrongInventory));

        assertThrows(IllegalArgumentException.class, () -> orderService.create(request));
    }

    @Test
    void findAll_returnsListOfOrders() {
        when(orderRepository.findAll()).thenReturn(List.of(order));
        when(orderItemRepository.findByOrderId(orderId)).thenReturn(List.of());

        List<OrderResponse> responses = orderService.findAll();

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(orderId, responses.get(0).getId());
    }

    @Test
    void findById_found() {
        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(orderItemRepository.findByOrderId(orderId)).thenReturn(List.of());

        OrderResponse response = orderService.findById(orderId);

        assertNotNull(response);
        assertEquals(orderId, response.getId());
        assertEquals("ORD-123", response.getOrderNo());
    }

    @Test
    void findById_notFound_throwsEntityNotFoundException() {
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> orderService.findById(orderId));
    }

    @Test
    void findByDealerId_success() {
        when(dealerRepository.findById(dealerId)).thenReturn(Optional.of(dealer));
        when(orderRepository.findByDealerId(dealerId)).thenReturn(List.of(order));
        when(orderItemRepository.findByOrderId(orderId)).thenReturn(List.of());

        List<OrderResponse> responses = orderService.findByDealerId(dealerId);

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(dealerId, responses.get(0).getDealerId());
    }

    @Test
    void update_success() {
        UpdateOrderRequest request = UpdateOrderRequest.builder()
                .status(OrderStatus.CONFIRMED)
                .build();

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);
        when(orderItemRepository.findByOrderId(orderId)).thenReturn(List.of());

        OrderResponse response = orderService.update(orderId, request);

        assertNotNull(response);
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
        verify(orderRepository).save(order);
    }

    @Test
    void update_invalidStatusTransition_throwsIllegalStateException() {
        order.setStatus(OrderStatus.CANCELLED);

        UpdateOrderRequest request = UpdateOrderRequest.builder()
                .status(OrderStatus.CONFIRMED)
                .build();

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));

        assertThrows(IllegalStateException.class, () -> orderService.update(orderId, request));
    }

    @Test
    void delete_success_pendingOrder() {
        order.setStatus(OrderStatus.PENDING);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));
        when(orderItemRepository.findByOrderId(orderId)).thenReturn(List.of());

        orderService.delete(orderId);

        verify(orderRepository).delete(order);
    }

    @Test
    void delete_confirmedOrder_throwsIllegalStateException() {
        order.setStatus(OrderStatus.CONFIRMED);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(order));

        assertThrows(IllegalStateException.class, () -> orderService.delete(orderId));
    }

    @Test
    void delete_notFound_throwsEntityNotFoundException() {
        when(orderRepository.findById(orderId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> orderService.delete(orderId));
    }

    // Helper method to set IDs using reflection
    private void setId(Object entity, UUID id) {
        try {
            var field = entity.getClass().getSuperclass().getSuperclass().getDeclaredField("id");
            field.setAccessible(true);
            field.set(entity, id);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

