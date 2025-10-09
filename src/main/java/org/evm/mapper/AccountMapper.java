package org.evm.mapper;

import org.evm.domain.dto.response.AccountResponse;
import org.evm.domain.entity.Account;

public class AccountMapper {
    public static AccountResponse mapToAccountDto(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getEmail(),
                account.getUsername(),
                account.getPhoneNumber(),
                account.getCreatedAt(),
                account.getLastModifiedAt(),
                account.getIsActive());
    }

    public static Account mapToAccount(AccountResponse accountDto) {
        Account account = new Account();
        account.setId(accountDto.getId());
        account.setEmail(accountDto.getEmail());
        account.setUsername(accountDto.getUsername());
        account.setPhoneNumber(accountDto.getPhoneNumber());
        account.setCreatedAt(accountDto.getCreatedAt());
        account.setLastModifiedAt(accountDto.getLastModifiedAt());
        account.setIsActive(accountDto.getIsActive());
        return account;
    }
}
