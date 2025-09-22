package org.evm.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.account.request.RegisterAccountRequest;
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
    public BaseResponse<AccountDto> createAccount(@RequestBody RegisterAccountRequest request) {
        return accountService.createAccount(request);
    }

    @GetMapping({ "{id}" })
    public ResponseEntity<AccountDto> getAccountById(@PathVariable("id") UUID id) {
        AccountDto accountDto = accountService.getAccountById(id);
        return ResponseEntity.ok(accountDto);
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts() {
        List<AccountDto> accountDto = accountService.getAllAccount();
        return ResponseEntity.ok(accountDto);
    }

    @PutMapping({ "{id}" })
    public ResponseEntity<AccountDto> updateAccount(@PathVariable("id") UUID id,
            @RequestBody AccountDto updateAccountDto) {
        AccountDto accountDto = accountService.updateAccount(id, updateAccountDto);
        return ResponseEntity.ok(accountDto);
    }

}
