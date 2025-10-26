package org.evm.domain.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateInventoryRequest {

    @Size(max = 150)
    private String name;

    @Min(0)
    private Integer quantity;

    @Min(0)
    private Integer qtyReserved;

    @Min(0)
    private Integer qtyIncoming;
}
