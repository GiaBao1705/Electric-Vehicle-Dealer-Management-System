package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.account.request.RegisterAccountRequest;
import org.evm.domain.entity.Account;
import org.evm.lib.base.dto.BaseResponse;
import org.evm.lib.base.exception.BaseException;
import org.evm.mapper.AccountMapper;
import org.evm.repository.AccountRepository;
import org.evm.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService{

    private final AccountRepository accountRepository;

    @Override
    public BaseResponse<AccountDto> createAccount(RegisterAccountRequest request) {
        var account = Account.builder()
                    .email(request.getEmail())
                    .username(request.getUsername())
                    .hashPassworld(request.getPassword())
                    .phoneNumber(request.getPhoneNumber())
                    .build();
        try {
            Account savedAccount = accountRepository.save(account);
            return BaseResponse.success("success", AccountMapper.mapToAccountDto(savedAccount));
        } catch (BaseException e) {
            throw new BaseException(e.getErrorCode());
        }
    }

    @Override
    public BaseResponse<List<AccountDto>> getAllAccount() {
        var accounts = accountRepository.findAll();
        List<AccountDto> accountDtos = new ArrayList<>();
        for (Account account : accounts) {
            accountDtos.add(AccountMapper.mapToAccountDto(account));
        }
        return BaseResponse.success("success", accountDtos);
    }

    @Override
    public BaseResponse<AccountDto> getAccountById(UUID id) {
        var account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + id));
        return BaseResponse.success("success", AccountMapper.mapToAccountDto(account));
    }

    @Override
    public BaseResponse<AccountDto> updateAccount(AccountDto accountDto) {
        var account = accountRepository.findById(accountDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + accountDto.getId()));
        try {
            account.setHashPassworld(accountDto.getPassword());
            var updateAccountObj = accountRepository.save(account);
            return BaseResponse.success("success", AccountMapper.mapToAccountDto(updateAccountObj));
        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

}
