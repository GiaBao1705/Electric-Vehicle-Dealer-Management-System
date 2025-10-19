package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateManufacturerRequest;
import org.evm.domain.dto.request.UpdateManufacturerRequest;
import org.evm.domain.dto.response.ManufacturerResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.ManufacturerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "manufacturers")
@PreAuthorize("hasRole(@roles.Admin)")
@Tag(name = "Manufacturer", description = "Manufacturer management endpoints, accessible only to Admin users")
public class ManufacturerController {

    private final ManufacturerService manufacturerService;

    @PostMapping
    @Operation(
            summary = "Create manufacturer"
    )
    public ResponseEntity<ApiResponse<ManufacturerResponse>> createManufacturer(@Valid @RequestBody CreateManufacturerRequest request) {
        var result = manufacturerService.createManufacturer(request);
        return Responses.ok(result, "Manufacturer created successfully");
    }

    @GetMapping
    @PreAuthorize("permitAll()")
    @Operation(
            summary = "Get manufacturers",
            description = "Retrieve all manufacturers, accessible to all users."
    )
    public ResponseEntity<ApiResponse<List<ManufacturerResponse>>> getManufacturers() {
        var result = manufacturerService.getAllManufacturer();
        return Responses.ok(result, "Manufacturers retrieved successfully");
    }

    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    @Operation(
            summary = "Get manufacturer by ID",
            description = "Retrieve a specific manufacturer by its ID, accessible to all users."
    )
    public ResponseEntity<ApiResponse<ManufacturerResponse>> getManufacturerById(@PathVariable Long id) {
        var result = manufacturerService.getManufacturerById(id);
        return Responses.ok(result, "Manufacturer retrieved successfully");
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update manufacturer"
    )
    public ResponseEntity<ApiResponse<ManufacturerResponse>> updateManufacturer(@PathVariable Long id, @Valid @RequestBody UpdateManufacturerRequest request) {
        var result = manufacturerService.updateManufacturer(id, request);
        return Responses.ok(result, "Manufacturer updated successfully");
    }

}
