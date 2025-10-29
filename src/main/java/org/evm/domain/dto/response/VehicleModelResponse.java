package org.evm.domain.dto.response;

import lombok.Builder;
import lombok.Data;
import org.evm.domain.constant.VehicleVersion;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class VehicleModelResponse {
    private UUID id;
    private String name;
    private BigDecimal basePrice;
    private int year;
    private int horsepower;
    private Integer rangeKm;
    private Double batteryCapacity;
    private String description;
    private Long manufacturerId;
    private String manufacturerName;
}