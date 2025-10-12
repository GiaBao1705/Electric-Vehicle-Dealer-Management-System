package org.evm.mapper;

import org.evm.domain.dto.response.InventoryResponse;
import org.evm.domain.entity.Inventory;

public class InventoryMapper {
    public static InventoryResponse toDto(Inventory inventory) {
        if (inventory == null)
            return null;
        return InventoryResponse.builder()
                .id(inventory.getId())
                .name(inventory.getName())
                .quantity(inventory.getQuantity())
                .minLevel(inventory.getMinLevel())
                .maxLevel(inventory.getMaxLevel())
                .dealerId(inventory.getDealer() != null ? inventory.getDealer().getId() : null)
                .dealerName(inventory.getDealer() != null ? inventory.getDealer().getName() : null)
                .vehicleId(inventory.getVehicles() != null ? inventory.getVehicles().getId() : null)
                .vehicleVin(inventory.getVehicles() != null ? inventory.getVehicles().getVin() : null)
                .vehicleCode(inventory.getVehicles() != null ? inventory.getVehicles().getCode() : null)
                .createdAt(inventory.getCreatedAt() != null ? inventory.getCreatedAt().toLocalDateTime() : null)
                .updatedAt(inventory.getLastModifiedAt() != null ? inventory.getLastModifiedAt().toLocalDateTime() : null)
                .build();
    }
}

