package org.evm.domain.dto.response;

import org.evm.domain.entity.AccountRole;

import java.util.List;

public class AccountResponse {
    private String email;

    private String username;

    private String hashPassword;

    private String phoneNumber;

    private List<AccountRole> accountRoles;

}
