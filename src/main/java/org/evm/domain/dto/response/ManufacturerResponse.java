package org.evm.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ManufacturerResponse {
    public long id;
    public String code;
    public String name;
    public String country;
    public boolean active;
    public int dealerCount;
}
