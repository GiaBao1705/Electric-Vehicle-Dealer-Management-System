package org.evm.domain.dto.request;

import lombok.Data;

import java.util.UUID;

@Data
public class UpdateAccountRequest {
    private UUID id;
    private String username;
    private String phoneNumber;
}
