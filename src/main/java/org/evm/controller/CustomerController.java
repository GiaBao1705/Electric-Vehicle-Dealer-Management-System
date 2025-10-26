package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.evm.domain.dto.request.CreateCustomerRequest;
import org.evm.domain.dto.request.UpdateCustomerRequest;
import org.evm.domain.dto.response.CustomerResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/customers")
@Tag(name = "Customer", description = "Customer management endpoints")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Create a new customer", description = "Create a new customer with the provided information")
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(
            @Valid @RequestBody CreateCustomerRequest request) {
        var response = customerService.createCustomer(request);
        return Responses.ok(response, "Customer created successfully");
    }

    @GetMapping
    @Operation(summary = "Get all customers", description = "Retrieve a list of all customers")
    public ResponseEntity<ApiResponse<List<CustomerResponse>>> getAllCustomers() {
        var result = customerService.getAllCustomers();
        return Responses.ok(result, "Customers retrieved successfully");
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get customer by ID", description = "Retrieve a specific customer by their ID")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable UUID id) {
        var result = customerService.getCustomerById(id);
        return Responses.ok(result, "Customer retrieved successfully");
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update customer by ID", description = "Update an existing customer's information")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCustomerRequest request) {
        var result = customerService.updateCustomer(id, request);
        return Responses.ok(result, "Customer updated successfully");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete customer by ID", description = "Delete a customer from the system")
    public ResponseEntity<ApiResponse<Void>> deleteCustomer(@PathVariable UUID id) {
        customerService.deleteCustomer(id);
        return Responses.ok(null, "Customer deleted successfully");
    }
}
