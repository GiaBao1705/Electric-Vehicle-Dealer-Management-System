package org.evm.domain.dto.request;

import lombok.Data;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleStatus;
import org.evm.domain.constant.VehicleVersion;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class UpdateVehicleRequest {
    private UUID id;
    private VehicleColor color;
    private VehicleStatus status;
    private VehicleVersion version;
    private Integer rangeKm;
}
