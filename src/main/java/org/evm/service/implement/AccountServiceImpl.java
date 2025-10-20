package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import org.evm.domain.dto.AccountDto;
import org.evm.domain.dto.request.RegisterAccountRequest;
import org.evm.domain.dto.request.UpdateAccountRequest;
import org.evm.domain.dto.response.AccountResponse;
import org.evm.domain.entity.Account;
import org.evm.exception.ValidationException;
import org.evm.exception.BaseException;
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
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public AccountResponse createAccount(RegisterAccountRequest request) {
        var account = Account.builder()
                .email(request.getEmail())
                .username(request.getUsername())
                .hashPassword(request.getPassword())
                .phoneNumber(request.getPhoneNumber())
                .build();
        try {
            Account savedAccount = accountRepository.save(account);
            return AccountMapper.mapToAccountDto(savedAccount);
        } catch (BaseException e) {
            throw new RuntimeException();
        }
    }

    @Override
    public List<AccountResponse> getAllAccount() {
        var accounts = accountRepository.findAll();
        List<AccountResponse> accountDtos = new ArrayList<>();
        for (Account account : accounts) {
            accountDtos.add(AccountMapper.mapToAccountDto(account));
        }
        return accountDtos;
    }

    @Override
    public AccountResponse getAccountById(UUID id) {
        var account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + id));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public void updateAccount(UpdateAccountRequest accountDto) {
        //region ON-GOING
        for (var field : accountDto.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            try {
                if (field.get(accountDto) == null) {
                    throw new ValidationException("Field " + field.getName() + " is null");
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        //endregion
        var account = accountRepository.findById(accountDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + accountDto.getId()));
//        try {
            var updateAccountObj = accountRepository.save(account);
//            return AccountMapper.mapToAccountDto(updateAccountObj);
//        } catch (RuntimeException e) {
//            throw new RuntimeException(e.getMessage());
//        }
    }
}
