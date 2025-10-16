package org.evm.controller;

import java.util.UUID;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateContractRequest;
import org.evm.domain.dto.request.SignContractRequest;
import org.evm.domain.dto.response.ContractResponse;
import org.evm.service.ContractService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("contracts")
@RequiredArgsConstructor
@Tag(name = "Contract Management", description = "Contract management endpoints")
public class ContractController {

    private final ContractService service;

    @PostMapping
    public ResponseEntity<ContractResponse> create(@RequestBody CreateContractRequest req) {
        return ResponseEntity.ok(service.createContract(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractResponse> get(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getContract(id));
    }

    @PostMapping("/{id}/sign")
    public ResponseEntity<ContractResponse> sign(
            @PathVariable UUID id, @RequestBody SignContractRequest req) {
        req.setContractId(id);
        return ResponseEntity.ok(service.signContract(req));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ContractResponse> cancel(
            @PathVariable UUID id, @RequestParam String reason) {
        return ResponseEntity.ok(service.cancelContract(id, reason));
    }

    @PostMapping("/{id}/pdf")
    public ResponseEntity<String> pdf(@PathVariable UUID id) {
        return ResponseEntity.ok(service.generateContractPdf(id));
    }
}
