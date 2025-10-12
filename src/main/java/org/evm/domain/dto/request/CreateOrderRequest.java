package org.evm.domain.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {

    @NotNull
    private UUID dealerId;

    @NotNull
    private UUID staffId;

    @NotNull
    private UUID customerId;

    @NotNull
    private List<OrderItemRequest> items;
}

