package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.entity.Vehicle;
import org.evm.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "vehicles")
@PreAuthorize("hasAnyRole(@roles.Admin, @roles.EvmStaff)")
@Tag(name = "Vehicle", description = "Vehicle management endpoints")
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
    @PreAuthorize("isAuthenticated()")
    @Operation(
            summary = "Get vehicles",
            description = "Retrieve a list of all vehicles. Accessible by any authenticated user."
    )
    public ResponseEntity<?> getVehicles() {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

    @GetMapping("{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(
            summary = "Get vehicle by ID",
            description = "Retrieve a specific vehicle by its ID. Accessible by any authenticated user."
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
