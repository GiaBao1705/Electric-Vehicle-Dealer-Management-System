package org.evm.domain.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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

    @Size(max = 150)
    private String name;

    @NotNull
    @Min(0)
    private Integer quantity;

    @Min(0)
    private Integer minLevel;

    @Min(0)
    private Integer maxLevel;

    @NotNull
    private UUID dealerId;

    @NotNull
    private UUID vehicleId;
}

