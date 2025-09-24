package org.evm.mapper;

import org.evm.domain.dto.AccountDto;
import org.evm.domain.entity.Account;

public class AccountMapper {
    public static AccountDto mapToAccountDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getEmail(),
                account.getUsername(),
                account.getPhoneNumber(),
                account.getHashPassworld(),
                account.getCreatedAt(),
                account.getLastModifiedAt(),
                account.getIsActive());
    }

    public static Account mapToAccount(AccountDto accountDto) {
        Account account = new Account();
        account.setId(accountDto.getId());
        account.setEmail(accountDto.getEmail());
        account.setUsername(accountDto.getUsername());
        account.setPhoneNumber(accountDto.getPhoneNumber());
        account.setHashPassworld(accountDto.getPassword());
        account.setCreatedAt(accountDto.getCreatedAt());
        account.setLastModifiedAt(accountDto.getUpdatedAt());
        account.setIsActive(accountDto.getIsActive());
        return account;
    }
}
