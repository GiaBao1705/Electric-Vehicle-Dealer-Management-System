package org.evm.service.implement;

import jakarta.persistence.EntityNotFoundException;
import org.evm.domain.dto.request.RegisterAccountRequest;
import org.evm.domain.dto.request.UpdateAccountRequest;
import org.evm.domain.dto.response.AccountResponse;
import org.evm.domain.entity.Account;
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
            // Skip accounts with admin role
            boolean isAdmin = account.getAccountRoles().stream()
                    .anyMatch(accountRole -> "ADMIN".equalsIgnoreCase(accountRole.getRole().getCode()));
            if (!isAdmin) {
                accountDtos.add(AccountMapper.mapToAccountDto(account));
            }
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
    public void updateAccount(UUID id, UpdateAccountRequest accountDto) {
        var account = accountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Account not found with id: " + id));

        // Update fields if provided
        if (accountDto.getUsername() != null) {
            account.setUsername(accountDto.getUsername());
        }
        if (accountDto.getPhoneNumber() != null) {
            account.setPhoneNumber(accountDto.getPhoneNumber());
        }

        accountRepository.save(account);
    }
}
