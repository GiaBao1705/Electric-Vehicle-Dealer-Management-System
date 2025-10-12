package org.evm.domain.dto.request;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateManufacturerRequest {
    private String code;

    private String name;

    private String country;

}

