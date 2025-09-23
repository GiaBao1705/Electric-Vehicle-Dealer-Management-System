package org.evm.domain.dto.account.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterAccountRequest {
    private String username;
    private String password;
    private String email;
    private String phoneNumber;
}