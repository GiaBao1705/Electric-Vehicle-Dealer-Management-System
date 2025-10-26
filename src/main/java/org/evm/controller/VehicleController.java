package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.domain.entity.Vehicle;
import org.evm.lib.api.ApiResponse;
import org.evm.service.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/vehicles")
@PreAuthorize("hasAnyRole(@roles.Admin, @roles.EvmStaff)")
@Tag(name = "Vehicle", description = "Vehicle management endpoints")
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    @Operation(
            summary = "Create vehicle"
    )
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(
            @RequestBody CreateVehicleRequest request) {
        return ResponseEntity.ok(vehicleService.createVehicle(request));
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(
            summary = "Get vehicles",
            description = "Retrieve a list of all vehicles. Accessible by any authenticated user."
    )
    public ResponseEntity<?> getVehicles() {
        return ResponseEntity.ok(vehicleService.getAll());
    }

    @GetMapping("{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(
            summary = "Get vehicle by ID",
            description = "Retrieve a specific vehicle by its ID. Accessible by any authenticated user."
    )
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable UUID id) {
        return ResponseEntity.ok(vehicleService.getById(id));
    }

    @GetMapping("/{modelId}/counts")
    public ResponseEntity<ApiResponse<List<VehicleResponse2>>> getVehicleByModelId(
            @PathVariable UUID modelId,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String version
    ) {
        List<VehicleResponse2> all = vehicleService.getVehicleByModelId(modelId);


        List<VehicleResponse2> filtered = all.stream()
                .filter(v -> color == null || v.getColor().name().equalsIgnoreCase(color))
                .filter(v -> version == null || v.getVersion().name().equalsIgnoreCase(version))
                .toList();

        return ResponseEntity.ok(ApiResponse.<List<VehicleResponse2>>builder()
                .success(true)
                .message("Vehicle summary retrieved successfully")
                .data(filtered)
                .build());
    }

    @PutMapping()
    @Operation(
            summary = "Update vehicle"
    )
    public ResponseEntity<VehicleResponse> updateVehicle(@RequestBody UpdateVehicleRequest request) {
        return ResponseEntity.ok(vehicleService.updateVehicle(request));
    }

    @GetMapping("{dealerId}/stock")
    @Operation(
            summary = "Get vehicles available in stock of a dealer"
    )
    public ResponseEntity<List<VehicleResponse>> getVehiclesInStock(@PathVariable UUID dealerId) {
        return ResponseEntity.ok(vehicleService.getVehiclesInStock(dealerId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole(@roles.Admin)")
    @Operation(summary = "Delete vehicle by ID")
    public ResponseEntity<Void> deleteVehicle(@PathVariable UUID id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }

}
