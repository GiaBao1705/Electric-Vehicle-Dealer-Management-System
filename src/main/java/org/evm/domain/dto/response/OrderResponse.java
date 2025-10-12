package org.evm.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private UUID id;
    private String orderNo;
    private UUID dealerId;
    private String dealerName;
    private UUID staffId;
    private String staffName;
    private UUID customerId;
    private String customerName;
    private BigDecimal totalPrice;
    private OrderStatus status;
    private LocalDateTime orderDate;
    private LocalDateTime createdAt;
    private List<OrderItemResponse> items;
}

