package org.evm.service;

import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.response.AccountResponse;
import org.evm.domain.dto.request.RegisterAccountRequest;
import org.evm.lib.base.dto.BaseResponse;

import java.util.List;
import java.util.UUID;

public interface AccountService {
    BaseResponse<List<AccountResponse>> getAllAccount();

    BaseResponse<AccountResponse> getAccountById(UUID id);

    BaseResponse<AccountResponse> createAccount(RegisterAccountRequest request);

    BaseResponse<AccountResponse> updateAccount(AccountDto accountDto);
}
