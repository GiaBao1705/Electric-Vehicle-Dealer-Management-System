package org.evm.domain.dto.request;

import lombok.Data;
import org.evm.domain.constant.VehicleColor;
import org.evm.domain.constant.VehicleVersion;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
public class CreateVehicleRequest {
    private String vin;
    private String code;
    private VehicleColor color;
    private VehicleVersion version;
    private OffsetDateTime mfgDate;
    private BigDecimal batteryKwh;
    private int rangeKm;
    private int seat;
    private int baseWarrantyMonths;


    private UUID modelId;
}
