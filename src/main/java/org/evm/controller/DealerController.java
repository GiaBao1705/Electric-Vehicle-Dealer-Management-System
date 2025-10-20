package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateDealerRequest;
import org.evm.domain.dto.request.UpdateDealerRequest;
import org.evm.domain.dto.response.DealerResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.DealerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "dealers")
@PreAuthorize("hasRole(@roles.Admin)")
@Tag(name = "Dealer", description = "Dealer management endpoints, accessible only by ADMIN users")
public class DealerController {

    private final DealerService dealerService;

    @PostMapping
    @Operation(summary = "Create dealer")
    public ResponseEntity<ApiResponse<DealerResponse>> createDealer(@Valid @RequestBody CreateDealerRequest request) {
        var result = dealerService.create(request);
        return Responses.ok(result, "Dealer created successfully");
    }

    @GetMapping
    @PreAuthorize("permitAll()")
    @Operation(summary = "Get dealers")
    public ResponseEntity<ApiResponse<List<DealerResponse>>> getDealers() {
        var result = dealerService.findAll();
        return Responses.ok(result, "Dealers retrieved successfully");
    }

    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    @Operation(summary = "Get dealer by ID")
    public ResponseEntity<ApiResponse<DealerResponse>> getDealerById(@PathVariable UUID id) {
        var result = dealerService.findById(id);
        return Responses.ok(result, "Dealer retrieved successfully");
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update dealer")
    public ResponseEntity<ApiResponse<DealerResponse>> updateDealer(@PathVariable UUID id, @Valid @RequestBody UpdateDealerRequest request) {
        var result = dealerService.update(id, request);
        return Responses.ok(result, "Dealer updated successfully");
    }

}
