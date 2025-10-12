package org.evm.service.implement;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateInventoryRequest;
import org.evm.domain.dto.request.UpdateInventoryRequest;
import org.evm.domain.dto.response.InventoryResponse;
import org.evm.domain.entity.Dealer;
import org.evm.domain.entity.Inventory;
import org.evm.domain.entity.Vehicle;
import org.evm.mapper.InventoryMapper;
import org.evm.repository.DealerRepository;
import org.evm.repository.InventoryRepository;
import org.evm.repository.VehicleRepository;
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
    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional
    public InventoryResponse create(CreateInventoryRequest request) {
        // Check if inventory already exists for this dealer and vehicle
        inventoryRepository.findByDealerIdAndVehiclesId(request.getDealerId(), request.getVehicleId())
                .ifPresent(inv -> {
                    throw new EntityExistsException("Inventory already exists for this dealer and vehicle");
                });

        Dealer dealer = dealerRepository.findById(request.getDealerId())
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + request.getDealerId()));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found with id: " + request.getVehicleId()));

        Inventory inventory = Inventory.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .minLevel(request.getMinLevel())
                .maxLevel(request.getMaxLevel())
                .dealer(dealer)
                .vehicles(vehicle)
                .build();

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
    public List<InventoryResponse> findByDealerId(UUID dealerId) {
        // Verify dealer exists
        dealerRepository.findById(dealerId)
                .orElseThrow(() -> new EntityNotFoundException("Dealer not found with id: " + dealerId));

        return inventoryRepository.findByDealerId(dealerId).stream()
                .map(InventoryMapper::toDto)
                .toList();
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
            inventory.setQuantity(request.getQuantity());
        }
        if (request.getMinLevel() != null) {
            inventory.setMinLevel(request.getMinLevel());
        }
        if (request.getMaxLevel() != null) {
            inventory.setMaxLevel(request.getMaxLevel());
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
}
