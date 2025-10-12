package org.evm.domain.dto.request;

import lombok.Data;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
public class CreateVehicleRequest {
    private String vin;
    private String code;
    private OffsetDateTime mfgDate;
    private BigDecimal price;
    private BigDecimal batteryKwh;
    private int rangeKm;
    private int seat;
    private int baseWarrantyMonths;
    private String color;
    private String status; // NEW, IN_STOCK, SOLD

    private UUID modelId; // VehicleModel liên kết
}
