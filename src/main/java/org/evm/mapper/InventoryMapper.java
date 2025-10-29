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
                .qtyOnHand(inventory.getQtyOnHand())
                .qtyReserved(inventory.getQtyReserved())
                .qtyIncoming(inventory.getQtyIncoming())
                .available(inventory.available())
                .dealerId(inventory.getDealer() != null ? inventory.getDealer().getId() : null)
                .dealerName(inventory.getDealer() != null ? inventory.getDealer().getName() : null)
                .vehicleModelId(inventory.getModels() != null ? inventory.getModels().getId() : null)
                .vehicleModelName(inventory.getModels() != null ? inventory.getModels().getName() : null)
                .createdAt(inventory.getCreatedAt() != null ? inventory.getCreatedAt().toLocalDateTime() : null)
                .updatedAt(
                        inventory.getLastModifiedAt() != null ? inventory.getLastModifiedAt().toLocalDateTime() : null)
                .build();
    }
}
