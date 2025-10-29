package org.evm.domain.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateVehicleModelRequest {
    private String name;
    private int year;
    private BigDecimal basePrice;
    private int horsepower;
    private Integer rangeKm;
    private Double batteryCapacity;
    private String description;
    private Long manufacturerId;
}
