package org.evm.domain.dto.dealer.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DealerDto {
    private UUID id;
    private String code;
    private String name;
    private String phone;
    private String email;
    private String address;
    private Long manufacturerId; // corrected to Long
    private UUID promotionId;
}
