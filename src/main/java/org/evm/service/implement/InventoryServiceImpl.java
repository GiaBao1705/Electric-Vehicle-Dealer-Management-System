package org.evm.service.implement;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateInventoryRequest;
import org.evm.domain.dto.request.UpdateInventoryRequest;
import org.evm.domain.dto.response.InventoryResponse;
import org.evm.domain.entity.Dealer;
import org.evm.domain.entity.Inventory;
import org.evm.domain.entity.VehicleModel;
import org.evm.mapper.InventoryMapper;
import org.evm.repository.DealerRepository;
import org.evm.repository.InventoryRepository;
import org.evm.repository.VehicleModelRepository;
import org.evm.service.InventoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final DealerRepository dealerRepository;
    private final VehicleModelRepository vehicleModelRepository;

    @Override
    @Transactional
    public InventoryResponse create(CreateInventoryRequest request) {
        // Check if inventory already exists for this dealer and vehicle model


        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + request.getDealerId()));

        VehicleModel model = vehicleModelRepository.findById(request.getModelId())
                .orElseThrow(
                        () -> new EntityNotFoundException("Vehicle model not found with id: " + request.getModelId()));

        Inventory existing = inventoryRepository.findByDealerId(dealer.getId())
                .orElse(null);

        Inventory inventory;
        if (existing != null) {

            existing.setQtyOnHand(existing.getQtyOnHand() + request.getQuantity());
            existing.setQuantity(existing.getQuantity() + request.getQuantity());
            inventory = existing;
        } else {

            inventory = Inventory.builder()
                    .name(dealer.getName())
                    .qtyOnHand(request.getQuantity())
                    .qtyReserved(0)
                    .qtyIncoming(0)
                    .quantity(request.getQuantity())
                    .dealer(dealer)
                    .models(model)
                    .build();
        }


        Inventory saved = inventoryRepository.save(inventory);

        return InventoryMapper.toDto(saved);
    }

    @Override
    public List<InventoryResponse> findAll() {
        return inventoryRepository.findAll().stream()
                .map(InventoryMapper::toDto)
                .toList();
    }

    @Override
    public InventoryResponse findById(UUID id) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found with id: " + id));
        return InventoryMapper.toDto(inventory);
    }


    @Override
    @Transactional
    public InventoryResponse update(UUID id, UpdateInventoryRequest request) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found with id: " + id));

        if (request.getName() != null) {
            inventory.setName(request.getName());
        }
        if (request.getQuantity() != null) {
            inventory.setQtyOnHand(request.getQuantity());
        }
        if (request.getQtyReserved() != null) {
            inventory.setQtyReserved(request.getQtyReserved());
        }
        if (request.getQtyIncoming() != null) {
            inventory.setQtyIncoming(request.getQtyIncoming());
        }

        Inventory updated = inventoryRepository.save(inventory);
        return InventoryMapper.toDto(updated);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inventory not found with id: " + id));
        inventoryRepository.delete(inventory);
    }

    @Override
    public Long getQuantityByModelId(UUID modelId) {
        return inventoryRepository.findQuantityByModelId(modelId);
    }

}
