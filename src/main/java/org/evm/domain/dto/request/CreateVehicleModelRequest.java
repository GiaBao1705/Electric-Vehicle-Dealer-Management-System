package org.evm.domain.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateVehicleModelRequest {
    private Long manufacturerId;
    private String name;
    private int year;
    private int horsepower;
    private String version;
    private BigDecimal basePrice;
    private int rangeKm; // Quãng đường 1 lần sạc
    private double batteryCapacity;
    private String description;
}
