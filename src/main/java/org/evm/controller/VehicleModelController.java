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
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vehicle-models")
@RequiredArgsConstructor
@Tag(name = "Vehicle Model Management", description = "Vehicle Model management endpoints")
public class VehicleModelController {

    private final VehicleModelService vehicleModelService;

    @PostMapping
    @Operation(summary = "Create vehicle model")
    public ResponseEntity<VehicleModel> createVehicleModel(@RequestBody CreateVehicleModelRequest request) {
        VehicleModel created = vehicleModelService.createVehicleModel(request);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "GetById vehicle model")
    public ResponseEntity<VehicleModelResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(vehicleModelService.getById(id));
    }

    @GetMapping
    @Operation(summary = "GetAll vehicle model")
    public ResponseEntity<List<VehicleModelResponse>> getAll() {
        return ResponseEntity.ok(vehicleModelService.getAll());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update vehicle model")
    public ResponseEntity<ApiResponse<VehicleModelResponse>> update(
            @PathVariable UUID id,
            @RequestBody UpdateVehicleModelRequest request) {
        return ResponseEntity.ok(vehicleModelService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete vehicle model")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        vehicleModelService.delete(id);
        return Responses.noContent("Delete Successfully");
    }
}
