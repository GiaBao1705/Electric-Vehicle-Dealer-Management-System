package org.evm.service.implement;

import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.account.request.RegisterAccountRequest;
import org.evm.domain.entity.Account;
import org.evm.exception.ResourceNotFoundException;
import org.evm.lib.base.dto.BaseResponse;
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

        Account account = Account.builder()
                .username(request.getUsername())
                .hashPassworld(request.getPassword())
                .build();
        Account savedAccount = accountRepository.save(account);

        return BaseResponse.success("success", AccountMapper.mapToAccountDto(savedAccount));
    }

    @Override
    public List<AccountDto> getAllAccount() {
        List<Account> accounts = accountRepository.findAll();
        List<AccountDto> accountDtos = new ArrayList<>();
        for (Account account : accounts) {
            accountDtos.add(AccountMapper.mapToAccountDto(account));
        }
        return accountDtos;
    }

    @Override
    public AccountDto getAccountById(UUID id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public AccountDto updateAccount(UUID id, AccountDto accountDto) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        account.setHashPassworld(accountDto.getPassword());
        Account updateAccountObj = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(updateAccountObj);
    }

}
