package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.entity.Dealer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "dealers")
@Tag(name = "Dealer Management", description = "Dealer management endpoints")
public class DealerController {

    @PostMapping
    @Operation(
            summary = "Create dealer"
    )
    public ResponseEntity<Dealer> createDealer(@RequestBody Dealer dealer) {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

    @GetMapping
    @Operation(
            summary = "Get dealers"
    )
    public ResponseEntity<?> getDealers() {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }
    @GetMapping("/{id}")
    @Operation(
            summary = "Get dealer by ID"
    )
    public ResponseEntity<?> getDealerById(@PathVariable UUID id) {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

    @PutMapping()
    @Operation(
            summary = "Update dealer"
    )
    public ResponseEntity<?> updateDealer(@RequestBody Dealer dealer)
    {
        // Implementation goes here
        return ResponseEntity.ok(null);
    }

}
