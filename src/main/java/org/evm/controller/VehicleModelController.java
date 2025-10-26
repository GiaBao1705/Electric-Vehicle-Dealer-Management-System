package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleModelRequest;
import org.evm.domain.dto.request.UpdateVehicleModelRequest;
import org.evm.domain.dto.response.VehicleModelResponse;
import org.evm.domain.entity.VehicleModel;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.VehicleModelService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/vehicle-models")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole(@roles.Admin, @roles.EvmStaff)")
@Tag(name = "Vehicle Model", description = "Vehicle Model management endpoints")
public class VehicleModelController {

    private final VehicleModelService vehicleModelService;

    @PostMapping
    @Operation(
            summary = "Create vehicle model",
            description = "Create a new vehicle model entry. Requires ADMIN or EVM_STAFF role."
    )
    public ResponseEntity<ApiResponse<VehicleModel>> createVehicleModel(@RequestBody CreateVehicleModelRequest request) {
        VehicleModel created = vehicleModelService.createVehicleModel(request);
        return Responses.ok(created, "VehicleModel created successfully");
    }

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "GetById vehicle model")
    public ResponseEntity<ApiResponse<VehicleModelResponse>> getById(@PathVariable UUID id) {
        return Responses.ok(vehicleModelService.getById(id), "Fetch VehicleModel by ID successful");
    }

    @GetMapping
    @Operation(summary = "GetAll vehicle model")
    public ResponseEntity<ApiResponse<List<VehicleModelResponse>>> getAll() {
        return Responses.ok(vehicleModelService.getAll(), "Fetch all VehicleModels successful");
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update vehicle model",
            description = "Update a vehicle model entry. Requires ADMIN or EVM_STAFF role."
    )
    public ResponseEntity<ApiResponse<VehicleModelResponse>> update(
            @PathVariable UUID id,
            @RequestBody UpdateVehicleModelRequest request) {
        return Responses.ok(vehicleModelService.update(id, request), "Update VehicleModel successful");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete vehicle model",
            description = "Remove a vehicle model entry. Requires ADMIN or EVM_STAFF role."
    )
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        vehicleModelService.delete(id);
        return Responses.noContent("Delete Successfully");
    }
}
