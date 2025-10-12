package org.evm.service;

import org.evm.domain.dto.request.CreateInventoryRequest;
import org.evm.domain.dto.request.UpdateInventoryRequest;
import org.evm.domain.dto.response.InventoryResponse;

import java.util.List;
import java.util.UUID;

public interface InventoryService {
    InventoryResponse create(CreateInventoryRequest request);

    List<InventoryResponse> findAll();

    InventoryResponse findById(UUID id);

    List<InventoryResponse> findByDealerId(UUID dealerId);

    InventoryResponse update(UUID id, UpdateInventoryRequest request);

    void delete(UUID id);
}
