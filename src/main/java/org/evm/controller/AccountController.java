package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.evm.domain.dto.request.ChangePasswordRequest;
import org.evm.domain.dto.request.RegisterAccountRequest;
import org.evm.domain.dto.request.UpdateAccountRequest;
import org.evm.domain.dto.response.AccountResponse;
import org.evm.lib.api.ApiResponse;
import org.evm.lib.api.Responses;
import org.evm.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/accounts")
@PreAuthorize("hasRole(@roles.Admin)")
@Tag(name = "Account", description = "User account management and profile endpoints")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @PreAuthorize("hasRole(@roles.Admin)")
    @Operation(
            summary = "Create a new user account",
            description = "Create a new user account. Accessible only by ADMIN users."
    )
    public ResponseEntity<ApiResponse<AccountResponse>> createAccount(@RequestBody RegisterAccountRequest request) {
        var response = accountService.createAccount(request);
        return Responses.ok(response, "Account created successfully");
    }

    @GetMapping({"{id}"})
    @Operation(
            summary = "Get account by ID"
    )
    public ResponseEntity<ApiResponse<AccountResponse>> getAccountById(@PathVariable("id") UUID id) {
        var result = accountService.getAccountById(id);
        return Responses.ok(result, "Account retrieved successfully");
    }

    @GetMapping
    @Operation(
            summary = "Get all accounts"
    )

    public ResponseEntity<ApiResponse<List<AccountResponse>>> getAllAccounts() {
        var result = accountService.getAllAccount();
        return Responses.ok(result, "Accounts retrieved successfully");
    }

    @PutMapping()
    @Operation(
            summary = "Update account by ID"
    )
    public ResponseEntity<ApiResponse<Void>> updateAccount(@RequestBody UpdateAccountRequest updateAccountResponse) {
        accountService.updateAccount(updateAccountResponse);
        return Responses.ok(null, "Account updated successfully");
    }

    @PutMapping("/password")
    @Operation(
            summary = "Change account password"
    )
    public ResponseEntity<ApiResponse<Void>> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        return Responses.noContent("Feature not implemented yet");
    }
}
