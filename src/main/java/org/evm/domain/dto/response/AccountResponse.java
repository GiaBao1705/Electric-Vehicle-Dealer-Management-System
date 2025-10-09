package org.evm.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {
    private UUID id;
    private String email;
    private String username;
    private String phoneNumber;
    private OffsetDateTime createdAt;
    private OffsetDateTime lastModifiedAt;
    private Boolean isActive;
}
