package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.dealer.request.DealerRequest;
import org.evm.domain.dto.dealer.response.DealerResponse;
import org.evm.lib.base.dto.BaseResponse;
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
@Tag(name = "Dealer Management", description = "Dealer management endpoints")
public class DealerController {

    private final DealerService dealerService;

    @PostMapping
    @Operation(
            summary = "Create dealer"
    )
    public ResponseEntity<BaseResponse<DealerResponse>> createDealer(@Valid @RequestBody DealerRequest request) {
        var result = dealerService.create(request);
        return ResponseEntity.status(result.getStatus()).body(result);
    }

    @GetMapping
    @SecurityRequirement(name = "bearerAuth")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Get dealers"
    )
    public ResponseEntity<BaseResponse<List<DealerResponse>>> getDealers() {
        var result = dealerService.findAll();
        return ResponseEntity.status(result.getStatus()).body(result);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get dealer by ID"
    )
    public ResponseEntity<BaseResponse<DealerResponse>> getDealerById(@PathVariable UUID id) {
        var result = dealerService.findById(id);
        return ResponseEntity.status(result.getStatus()).body(result);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update dealer"
    )
    public ResponseEntity<BaseResponse<DealerResponse>> updateDealer(@PathVariable UUID id, @Valid @RequestBody DealerRequest request) {
        var result = dealerService.update(id, request);
        return ResponseEntity.status(result.getStatus()).body(result);
    }

}
