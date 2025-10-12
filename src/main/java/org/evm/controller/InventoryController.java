package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateInventoryRequest;
import org.evm.domain.dto.request.UpdateInventoryRequest;
import org.evm.domain.dto.response.InventoryResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("inventories")
@Tag(name = "Inventory Management", description = "Inventory management endpoints")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_DEALER_MANAGER')")
    @Operation(summary = "Create inventory", description = "Create a new inventory entry. Requires ADMIN or DEALER_MANAGER role.")
    public ResponseEntity<ApiResponse<InventoryResponse>> createInventory(@Valid @RequestBody CreateInventoryRequest request) {
        var result = inventoryService.create(request);
        return Responses.ok(result, "Inventory created successfully");
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_DEALER_MANAGER', 'ROLE_DEALER_STAFF')")
    @Operation(summary = "Get all inventories", description = "Retrieve all inventory entries. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<List<InventoryResponse>>> getInventories() {
        var result = inventoryService.findAll();
        return Responses.ok(result, "Inventories retrieved successfully");
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_DEALER_MANAGER', 'ROLE_DEALER_STAFF')")
    @Operation(summary = "Get inventory by ID", description = "Retrieve a specific inventory entry by ID. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<InventoryResponse>> getInventoryById(@PathVariable UUID id) {
        var result = inventoryService.findById(id);
        return Responses.ok(result, "Inventory retrieved successfully");
    }

    @GetMapping("/dealer/{dealerId}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_DEALER_MANAGER', 'ROLE_DEALER_STAFF')")
    @Operation(summary = "Get inventories by dealer", description = "Retrieve all inventory entries for a specific dealer. Requires ADMIN, DEALER_MANAGER, or DEALER_STAFF role.")
    public ResponseEntity<ApiResponse<List<InventoryResponse>>> getInventoriesByDealer(@PathVariable UUID dealerId) {
        var result = inventoryService.findByDealerId(dealerId);
        return Responses.ok(result, "Dealer inventories retrieved successfully");
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_DEALER_MANAGER')")
    @Operation(summary = "Update inventory", description = "Update an existing inventory entry. Requires ADMIN or DEALER_MANAGER role.")
    public ResponseEntity<ApiResponse<InventoryResponse>> updateInventory(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateInventoryRequest request) {
        var result = inventoryService.update(id, request);
        return Responses.ok(result, "Inventory updated successfully");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_DEALER_MANAGER')")
    @Operation(summary = "Delete inventory", description = "Delete an inventory entry. Requires ADMIN or DEALER_MANAGER role.")
    public ResponseEntity<ApiResponse<Void>> deleteInventory(@PathVariable UUID id) {
        inventoryService.delete(id);
        return Responses.ok(null, "Inventory deleted successfully");
    }
}
