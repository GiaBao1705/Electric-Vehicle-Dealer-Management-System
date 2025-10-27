package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateVehicleRequest;
import org.evm.domain.dto.request.UpdateVehicleRequest;
import org.evm.domain.dto.request.VehicleSearchRequest;
import org.evm.domain.dto.response.VehicleResponse;
import org.evm.domain.dto.response.VehicleResponse2;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.VehicleService;
import org.springdoc.core.annotations.ParameterObject;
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

    @PostMapping(consumes = {"multipart/form-data"})
    @Operation(summary = "Create vehicle (multipart, enum visible in Swagger)")
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(
            @ModelAttribute CreateVehicleRequest request
    ) {
        return Responses.ok(vehicleService.createVehicle(request), "Vehicle created successfully");
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Get vehicles", description = "Retrieve a list of all vehicles. Accessible by any authenticated user.")
    public ResponseEntity<ApiResponse<List<VehicleResponse>>> getVehicles() {
        return Responses.ok(vehicleService.getAll(), "Vehicles retrieved successfully");
    }

    @GetMapping("{id}")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Get vehicle by ID", description = "Retrieve a specific vehicle by its ID. Accessible by any authenticated user.")
    public ResponseEntity<ApiResponse<VehicleResponse>> getVehicleById(@PathVariable UUID id) {
        return Responses.ok(vehicleService.getById(id), "Vehicle retrieved successfully");
    }

    @GetMapping("/{modelId}/counts")
    @Operation(summary = "Get vehicle summary by model ID with status IN_FACTORY")
    public ResponseEntity<ApiResponse<List<VehicleResponse2>>> getVehicleByModelId(
            @PathVariable UUID modelId) {
        List<VehicleResponse2> result = vehicleService.getVehicleByModelId(modelId);
        return Responses.ok(result, "Vehicle summary retrieved successfully");
    }

    @PutMapping()
    @Operation(summary = "Update vehicle")
    public ResponseEntity<ApiResponse<VehicleResponse>> updateVehicle(@RequestBody UpdateVehicleRequest request) {
        return Responses.ok(vehicleService.updateVehicle(request), "Vehicle updated successfully");
    }

    @GetMapping("{dealerId}/stock")
    @Operation(summary = "Get vehicles available in stock of a dealer")
    public ResponseEntity<ApiResponse<List<VehicleResponse>>> getVehiclesInStock(@PathVariable UUID dealerId) {
        return Responses.ok(vehicleService.getVehiclesInStock(dealerId), "Vehicles in stock retrieved successfully");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole(@roles.Admin)")
    @Operation(summary = "Delete vehicle by ID")
    public ResponseEntity<ApiResponse<Void>> deleteVehicle(@PathVariable UUID id) {
        vehicleService.deleteVehicle(id);
        return Responses.noContent("Vehicle deleted successfully");
    }

    @GetMapping("/search")
    @PreAuthorize("isAuthenticated()")
    @Operation(summary = "Dynamic search vehicles", description = "Search vehicles with multiple optional filters using Specification API. "
            + "All fields are optional - only non-null fields will be used for filtering. "
            + "For 'statuses' parameter, you can pass multiple values like: ?statuses=IN_STOCK&statuses=ALLOCATED")
    public ResponseEntity<ApiResponse<List<VehicleResponse>>> searchVehicles(
            @ParameterObject VehicleSearchRequest searchRequest) {
        List<VehicleResponse> results = vehicleService.searchVehicles(searchRequest);
        return Responses.ok(results, "Vehicles found: " + results.size());
    }
}
