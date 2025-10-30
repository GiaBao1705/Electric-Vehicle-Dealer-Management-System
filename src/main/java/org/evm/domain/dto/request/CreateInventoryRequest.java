package org.evm.domain.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateInventoryRequest {

    @NotNull
    private UUID dealerId;

    @NotNull
    private UUID modelId;

    @NotNull
    private UUID vehicleId;

    @NotNull
    @Min(0)
    private Integer quantity;
}
