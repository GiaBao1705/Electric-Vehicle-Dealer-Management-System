package org.evm.domain.dto.request;

import java.util.Map;
import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignContractRequest {
    private UUID contractId;
    private String signerRole;   // "BUYER"  "SELLER"
    private String signerName;
    private String signerIdNo;
    private SignaturePayload signaturePayload;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SignaturePayload {
        private String type;
        private String value;
    }
}