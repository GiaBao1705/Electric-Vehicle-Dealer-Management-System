package org.evm.domain.other;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.evm.domain.constant.JwtTokenType;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountClaims {
    private String username;
    private List<String> roles;
    private JwtTokenType tokenType;
    private String sessionId;
}