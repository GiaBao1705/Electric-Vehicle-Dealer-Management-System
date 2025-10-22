package org.evm.controller;

import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.evm.domain.dto.request.CreateContractRequest;
import org.evm.domain.dto.request.SignContractRequest;
import org.evm.domain.dto.response.ContractResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.ContractService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("contracts")
@RequiredArgsConstructor
@Tag(name = "Contract", description = "Contract management endpoints")
public class ContractController {

    private final ContractService service;

    @PostMapping
    public ResponseEntity<ApiResponse<ContractResponse>> create(@RequestBody CreateContractRequest req) {
        var result = service.createContract(req);
        return Responses.ok(result, "Contract created successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ContractResponse>> get(@PathVariable UUID id) {
        var result = service.getContract(id);
        return Responses.ok(result, "Contract retrieved successfully");
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ContractResponse>>> getAll() {
        var result = service.getAllContracts();
        return Responses.ok(result, "All contracts retrieved successfully");
    }

    @PostMapping("/{id}/sign")
    public ResponseEntity<ApiResponse<ContractResponse>> sign(
            @PathVariable UUID id, @RequestBody SignContractRequest req) {
        req.setContractId(id);
        var result = service.signContract(req);
        return Responses.ok(result, "Contract signed successfully");
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<ContractResponse>> cancel(
            @PathVariable UUID id, @RequestParam String reason) {
        var result = service.cancelContract(id, reason);
        return Responses.ok(result, "Contract cancelled successfully");
    }

    @PostMapping("/{id}/pdf")
    public ResponseEntity<ApiResponse<String>> pdf(@PathVariable UUID id) {
        var pdfPath = service.generateContractPdf(id);
        return Responses.ok(pdfPath, "PDF generated successfully");
    }
}
