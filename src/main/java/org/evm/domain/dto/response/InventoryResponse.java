package org.evm.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponse {
    private UUID id;
    private String name;
    private Integer quantity;
    private Integer minLevel;
    private Integer maxLevel;
    private UUID dealerId;
    private String dealerName;
    private UUID vehicleId;
    private String vehicleVin;
    private String vehicleCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

