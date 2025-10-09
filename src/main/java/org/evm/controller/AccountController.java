package org.evm.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.request.ChangePasswordRequest;
import org.evm.domain.dto.request.RegisterAccountRequest;
import org.evm.domain.dto.response.AccountResponse;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/accounts")
@Tag(name = "Account Management", description = "User account management and profile endpoints")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @Operation(
            summary = "Create a new user account"
    )
    public ResponseEntity<BaseResponse<AccountResponse>> createAccount(@RequestBody RegisterAccountRequest request) {
        var response = accountService.createAccount(request);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping({ "{id}" })
    @Operation(
            summary = "Get account by ID"
    )
    public ResponseEntity<BaseResponse<AccountResponse>> getAccountById(@PathVariable("id") UUID id) {
        var result = accountService.getAccountById(id);
        return ResponseEntity.status(result.getStatus()).body(result);
    }

    @GetMapping
    @Operation(
            summary = "Get all accounts"
    )
    public ResponseEntity<BaseResponse<List<AccountResponse>>> getAllAccounts() {
        var result = accountService.getAllAccount();
        return ResponseEntity.status(result.getStatus()).body(result);
    }

    @PutMapping()
    @Operation(
            summary = "Update account by ID"
    )
    public ResponseEntity<BaseResponse<AccountResponse>> updateAccount(@RequestBody AccountDto updateAccountResponse) {
        var result = accountService.updateAccount(updateAccountResponse);
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/password")
    @Operation(
            summary = "Change account password"
    )
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        return ResponseEntity.ok("Feature not implemented yet");
    }
}
