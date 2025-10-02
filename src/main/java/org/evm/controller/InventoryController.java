package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("inventories")
@Tag(name = "Inventory Management", description = "Inventory management endpoints")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    @Operation(
            summary = "Create inventories"
    )
    public ResponseEntity<?> CreateInventories(){
        return ResponseEntity.ok(null);
    }

    @GetMapping
    @Operation(
        summary = "Get inventories"
    )
    public ResponseEntity<?> GetInventories()
    {
        return ResponseEntity.ok(null);
    }

    @PutMapping
    @Operation(
            summary = "Update inventories"
    )
    public ResponseEntity<?> UpdateInventories()
    {
        return ResponseEntity.ok(null);
    }
}
