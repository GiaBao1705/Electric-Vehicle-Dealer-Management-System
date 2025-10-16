package org.evm.service;

import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.request.UpdateAccountRequest;
import org.evm.domain.dto.response.AccountResponse;
import org.evm.domain.dto.request.RegisterAccountRequest;

import java.util.List;
import java.util.UUID;

public interface AccountService {
    List<AccountResponse> getAllAccount();

    AccountResponse getAccountById(UUID id);

    AccountResponse createAccount(RegisterAccountRequest request);

    void updateAccount(UpdateAccountRequest accountDto);
}
