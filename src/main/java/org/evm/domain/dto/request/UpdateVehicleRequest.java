package org.evm.domain.dto.request;

import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class UpdateVehicleRequest {
    private UUID id;
    private String color;
    private String status; // NEW, IN_STOCK, SOLD
    private BigDecimal price;
    private Integer rangeKm;
}
