package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleModelRequest;
import org.evm.domain.entity.VehicleModel;
import org.evm.service.VehicleModelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
