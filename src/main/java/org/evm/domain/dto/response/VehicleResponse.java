package org.evm.domain.dto.response;

import lombok.Builder;
import lombok.Data;
import org.evm.domain.constant.VehicleColor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class VehicleResponse {
    private UUID id;
    private String vin;
    private String code;
    private VehicleColor color;
    private String status;
    private Integer rangeKm;
    private Integer seat;
    private BigDecimal batteryKwh;
    private Double price;
    private String modelName;
    private String manufacturerName;
    private UUID dealerId;
}