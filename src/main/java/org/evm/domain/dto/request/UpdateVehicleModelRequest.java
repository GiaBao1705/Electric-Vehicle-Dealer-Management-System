package org.evm.domain.dto.request;

import lombok.Data;

@Data
public class UpdateVehicleModelRequest {
    private String name;
    private int year;
    private int horsepower;
    private String version;
    private Integer rangeKm;
    private Double batteryCapacity;
    private String description;
    private Long manufacturerId;
}
