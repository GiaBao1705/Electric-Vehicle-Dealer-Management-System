package org.evm.service;

import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.account.request.RegisterAccountRequest;
import org.evm.lib.base.dto.BaseResponse;

import java.util.List;
import java.util.UUID;

public interface AccountService {
    List<AccountDto> getAllAccount();

    AccountDto getAccountById(UUID id);

    BaseResponse<AccountDto> createAccount(RegisterAccountRequest request);

    AccountDto updateAccount(UUID id, AccountDto accountDto);
}
