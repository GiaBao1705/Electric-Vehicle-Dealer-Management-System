package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.entity.Vehicle;
import org.evm.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "vehicles")
@Tag(name = "Vehicle Management", description = "Vehicle management endpoints")
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    @Operation(
            summary = "Create vehicle"
    )
    public ResponseEntity<Vehicle> createVehicle(@RequestBody CreateVehicleRequest request) {
        Vehicle created = vehicleService.createVehicle(request);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    @Operation(
            summary = "Get vehicles"
    )
    public ResponseEntity<?> getVehicles() {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

    @GetMapping("{id}")
    @Operation(
            summary = "Get vehicle by ID"
    )
    public ResponseEntity<?> getVehicleById(@PathVariable UUID id) {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

    @PutMapping()
    @Operation(
            summary = "Update vehicle"
    )
    public ResponseEntity<?> updateVehicle(@RequestBody Vehicle vehicle) {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

    @GetMapping("{dealerId}/stock")
    @Operation(
            summary = "Get vehicles available in stock of a dealer"
    )
    public ResponseEntity<?> getVehiclesInStock(UUID dealerId) {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }


}
